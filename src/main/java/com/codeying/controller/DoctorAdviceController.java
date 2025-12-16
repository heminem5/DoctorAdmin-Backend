package com.codeying.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.codeying.component.excel.ExcelLogs;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileItemFactory;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

import org.springframework.util.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.codeying.component.*;
import com.codeying.component.utils.*;
import com.codeying.component.excel.ExcelUtil;
import com.codeying.entity.*;
import com.codeying.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import java.io.InputStream;
import java.util.*;
import java.io.File;
import java.io.IOException;
import org.springframework.web.multipart.MultipartFile;
import org.apache.commons.io.FileUtils;
import javax.servlet.ServletOutputStream;
/** 医生建议控制器 关于医生建议的增删改查操作都在这 */
@Controller
@RequestMapping("doctorAdvice")
public class DoctorAdviceController extends BaseController {

  // 医生建议列表数据
  @RequestMapping("list")
  @ResponseBody
  public ApiResult list(Integer current, Integer size) {
    current = current == null ? 1 : current; // 默认第一页
    size = size == null ? 20 : size; // 默认每页条数
    Map<String, Object> model = new HashMap<>();
    // 获取列表数据
    QueryWrapper<DoctorAdvice> queryWrapper = queryWrapper(); // 分页大小
    IPage<DoctorAdvice> pageInfo =
        new Page<DoctorAdvice>().setCurrent(current).setSize(size); // 分页大小
    pageInfo = doctorAdviceService.page(pageInfo, queryWrapper);
    // 获取到的医生建议
    List<DoctorAdvice> dataList = pageInfo.getRecords();

    StringBuilder statisticInfo = new StringBuilder();
    // 循环遍历list数据，统计、获取外键数据
    for (DoctorAdvice stAv : dataList) {
      // 获取外键数据:医生
      stAv.setDoidFrn(doctorService.getById(stAv.getDoid()));
      // 获取外键数据:患者
      stAv.setHuanzFrn(patientService.getById(stAv.getHuanz()));
    }

    PagerVO<DoctorAdvice> pagerVO = new PagerVO<>(pageInfo); // 可以承载除了page的额外信息
    pagerVO.setStatisticInfo(statisticInfo.toString());
    return successData(pagerVO);
  }

  private QueryWrapper<DoctorAdvice> queryWrapper() {
    // 用于存储查询的条件
    QueryWrapper<DoctorAdvice> paramMap = new QueryWrapper<>();
    String id = req.getParameter("id");
    paramMap.eq(!StringUtils.isEmpty(id), "id", id);
    String doid = req.getParameter("doid");
    if (!StringUtils.isEmpty(doid)) {
      paramMap.eq("doid", doid);
    }
    String huanz = req.getParameter("huanz");
    if (!StringUtils.isEmpty(huanz)) {
      paramMap.eq("huanz", huanz);
    }
    // Doctor TODO 只能查看 和自己相关的信息！
    if (req.getSession().getAttribute("role").equals("doctor")) {
      paramMap.eq("doid", ((Doctor) req.getSession().getAttribute("user")).getId()); // 只能查看和自己相关的内容
    }
    // Patient TODO 只能查看 和自己相关的信息！
    if (req.getSession().getAttribute("role").equals("patient")) {
      paramMap.eq(
          "huanz", ((Patient) req.getSession().getAttribute("user")).getId()); // 只能查看和自己相关的内容
    }

    String orderByStr = "id desc"; // 默认根据id降序排序
    // 默认按照id排序
    paramMap.last("order by " + orderByStr);
    return paramMap;
  }

  // 医生建议详情
  @RequestMapping("detail")
  @ResponseBody
  public ApiResult detail(String id) {
    DoctorAdvice entity = doctorAdviceService.getById(id);
    // 获取外键数据：医生
    entity.setDoidFrn(doctorService.getById(entity.getDoid()));
    // 获取外键数据：患者
    entity.setHuanzFrn(patientService.getById(entity.getHuanz()));
    return successData(entity);
  }

  // 医生建议保存
  @RequestMapping("save")
  @ResponseBody
  public ApiResult save(@RequestBody DoctorAdvice entityTemp) {
    String id = entityTemp.getId(); // 主键
    String doid = entityTemp.getDoid(); // 医生
    String huanz = entityTemp.getHuanz(); // 患者
    String jiany = entityTemp.getJiany(); // 建议
    String xiangq = entityTemp.getXiangq(); // 建议详情
    Date createtime = entityTemp.getCreatetime(); // 建议时间

    // 新增或更新
    boolean res = false;
    if (entityTemp.getId() == null || "".equals(entityTemp.getId())) { // 新增
      id = CommonUtils.newId();
      entityTemp.setId(id);
      createtime = new Date();
      entityTemp.setCreatetime(createtime);
      // =========添加之前

      // =========添加之前
      res = doctorAdviceService.save(entityTemp);
    } else {
      // =========修改之前

      // =========修改之前
      res = doctorAdviceService.updateById(entityTemp);
    }
    return res ? ApiResult.successMsg("保存成功") : ApiResult.fail("保存失败"); // 标记保存成功
  }

  // 医生建议删除
  @RequestMapping("delete")
  @ResponseBody
  public ApiResult delete(String id) {
    DoctorAdvice delTemp = doctorAdviceService.getById(id);
    // =========删除之前

    // =========删除之前
    // 根据ID删除记录
    boolean res = doctorAdviceService.removeById(id);
    return res ? success() : fail();
  }

  // 从excel导入数据
  @PostMapping("excel")
  @ResponseBody
  public ApiResult importexcel(@RequestParam("file") MultipartFile excel) throws IOException {
    if (excel != null) {
      try {
        InputStream inputStream = excel.getInputStream();
        Collection<Map> importExcel =
            ExcelUtil.importExcel(
                Map.class, inputStream, "yyyy年MM月dd日 HH:mm:ss", new ExcelLogs(), 0);
        List<DoctorAdvice> list = new ArrayList<>();
        for (Map m : importExcel) {
          DoctorAdvice entity = new DoctorAdvice();
          entity.setId(CommonUtils.newId());
          Doctor doid = doctorService.getBy("name", (String) m.get("医生"));
          if (doid != null) {
            entity.setDoid(doid.getId());
          }
          Patient huanz = patientService.getBy("name", (String) m.get("患者"));
          if (huanz != null) {
            entity.setHuanz(huanz.getId());
          }
          entity.setJiany((String) m.get("建议"));
          entity.setXiangq((String) m.get("建议详情"));
          entity.setCreatetime(DateUtil.strToDate((String) m.get("建议时间"))); // 时间
          list.add(entity);
        }
        doctorAdviceService.saveBatch(list);
        return ApiResult.successMsg("导入成功");
      } catch (Exception e) {
        e.printStackTrace();
        return ApiResult.fail("文件解析失败,请检查内容是否正确！");
      }
    } else {
      return (ApiResult.fail("请选择文件"));
    }
  }

  // 导出excel
  @RequestMapping("excel")
  public void excel() throws IOException {
    // 获取数据
    QueryWrapper<DoctorAdvice> queryWrapper = queryWrapper();
    List<DoctorAdvice> data = doctorAdviceService.list(queryWrapper);
    // 循环遍历list数据，统计、获取外键数据
    for (DoctorAdvice stAv : data) {
      // 获取外键数据:医生
      stAv.setDoidFrn(doctorService.getById(stAv.getDoid()));
      stAv.setDoid(stAv.getDoidFrn().getName());
      // 获取外键数据:患者
      stAv.setHuanzFrn(patientService.getById(stAv.getHuanz()));
      stAv.setHuanz(stAv.getHuanzFrn().getName());
    }
    HashMap<String, String> headMap = new LinkedHashMap<>();
    headMap.put("doid", "医生");
    headMap.put("huanz", "患者");
    headMap.put("jiany", "建议");
    headMap.put("xiangq", "建议详情");
    headMap.put("createtime", "建议时间");
    Collection<Object> dataset = new ArrayList<>(data);
    resp.setHeader("Content-Disposition", "attachment; filename=" + "doctorAdvice.xls");
    resp.setDateHeader("expries", -1);
    resp.setHeader("Cache-Control", "no-cache");
    resp.setHeader("Pragma", "no-cache");
    ServletOutputStream servletOutputStream = null;
    try {
      servletOutputStream = resp.getOutputStream();
      ExcelUtil.exportExcel(headMap, dataset, servletOutputStream);
      servletOutputStream.close();
    } catch (IOException e) {
      System.out.println("IOException");
    }
  }
}

