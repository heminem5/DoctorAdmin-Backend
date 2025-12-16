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
/** 医生控制器 关于医生的增删改查操作都在这 */
@Controller
@RequestMapping("doctor")
public class DoctorController extends BaseController {

  // 医生列表数据
  @RequestMapping("list")
  @ResponseBody
  public ApiResult list(Integer current, Integer size) {
    current = current == null ? 1 : current; // 默认第一页
    size = size == null ? 20 : size; // 默认每页条数
    Map<String, Object> model = new HashMap<>();
    // 获取列表数据
    QueryWrapper<Doctor> queryWrapper = queryWrapper(); // 分页大小
    IPage<Doctor> pageInfo = new Page<Doctor>().setCurrent(current).setSize(size); // 分页大小
    pageInfo = doctorService.page(pageInfo, queryWrapper);
    // 获取到的医生
    List<Doctor> dataList = pageInfo.getRecords();

    // 定义需要统计的字段
    double sumage = 0;

    StringBuilder statisticInfo = new StringBuilder();
    // 循环遍历list数据，统计、获取外键数据
    for (Doctor stAv : dataList) {
      if (stAv.getAge() != null) sumage += stAv.getAge();
    }

    if (dataList.size() > 0) {
      statisticInfo
          .append("年龄平均：")
          .append(String.format("%.2f", sumage / dataList.size()))
          .append("; ");
    }
    PagerVO<Doctor> pagerVO = new PagerVO<>(pageInfo); // 可以承载除了page的额外信息
    pagerVO.setStatisticInfo(statisticInfo.toString());
    return successData(pagerVO);
  }

  private QueryWrapper<Doctor> queryWrapper() {
    // 用于存储查询的条件
    QueryWrapper<Doctor> paramMap = new QueryWrapper<>();
    String id = req.getParameter("id");
    paramMap.eq(!StringUtils.isEmpty(id), "id", id);
    String username = req.getParameter("username");
    if (!StringUtils.isEmpty(username)) {
      paramMap.like("username", username);
    }
    String name = req.getParameter("name");
    if (!StringUtils.isEmpty(name)) {
      paramMap.like("name", name);
    }
    String gender = req.getParameter("gender");
    if (!StringUtils.isEmpty(gender)) {
      paramMap.eq("gender", gender);
    }

    String orderByStr = "id desc"; // 默认根据id降序排序
    // 默认按照id排序
    paramMap.last("order by " + orderByStr);
    return paramMap;
  }

  // 医生详情
  @RequestMapping("detail")
  @ResponseBody
  public ApiResult detail(String id) {
    Doctor entity = doctorService.getById(id);
    return successData(entity);
  }

  // 医生保存
  @RequestMapping("save")
  @ResponseBody
  public ApiResult save(@RequestBody Doctor entityTemp) {
    String id = entityTemp.getId(); // 主键
    String username = entityTemp.getUsername(); // 用户名
    String password = entityTemp.getPassword(); // 密码
    String name = entityTemp.getName(); // 姓名
    String gender = entityTemp.getGender(); // 性别
    String tele = entityTemp.getTele(); // 电话
    String numb = entityTemp.getNumb(); // 编号
    Integer age = entityTemp.getAge(); // 年龄

    // 新增或更新
    boolean res = false;
    if (entityTemp.getId() == null || "".equals(entityTemp.getId())) { // 新增
      id = CommonUtils.newId();
      entityTemp.setId(id);
      // 唯一字段，则在此校验
      QueryWrapper<Doctor> wrapperusername = new QueryWrapper();
      wrapperusername.eq("username", entityTemp.getUsername());
      if (doctorService.list(wrapperusername).size() > 0) {
        return fail("用户名 已存在！");
      }
      // 唯一字段，则在此校验
      QueryWrapper<Doctor> wrappername = new QueryWrapper();
      wrappername.eq("name", entityTemp.getName());
      if (doctorService.list(wrappername).size() > 0) {
        return fail("姓名 已存在！");
      }
      // 唯一字段，则在此校验
      QueryWrapper<Doctor> wrappernumb = new QueryWrapper();
      wrappernumb.eq("numb", entityTemp.getNumb());
      if (doctorService.list(wrappernumb).size() > 0) {
        return fail("编号 已存在！");
      }
      // =========添加之前

      // =========添加之前
      res = doctorService.save(entityTemp);
    } else {
      // =========修改之前

      // =========修改之前
      res = doctorService.updateById(entityTemp);
    }
    return res ? ApiResult.successMsg("保存成功") : ApiResult.fail("保存失败"); // 标记保存成功
  }

  // 医生删除
  @RequestMapping("delete")
  @ResponseBody
  public ApiResult delete(String id) {
    Doctor delTemp = doctorService.getById(id);
    // =========删除之前

    // =========删除之前
    // 根据ID删除记录
    boolean res = doctorService.removeById(id);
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
        List<Doctor> list = new ArrayList<>();
        for (Map m : importExcel) {
          Doctor entity = new Doctor();
          entity.setId(CommonUtils.newId());
          entity.setUsername((String) m.get("用户名"));
          entity.setPassword((String) m.get("密码"));
          entity.setName((String) m.get("姓名"));
          entity.setGender((String) m.get("性别"));
          entity.setTele((String) m.get("电话"));
          entity.setNumb((String) m.get("编号"));
          Integer age = MyUtils.strToInt(((String) m.get("年龄")));
          if (age != null) {
            entity.setAge(age);
          }
          list.add(entity);
        }
        doctorService.saveBatch(list);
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
    QueryWrapper<Doctor> queryWrapper = queryWrapper();
    List<Doctor> data = doctorService.list(queryWrapper);
    // 循环遍历list数据，统计、获取外键数据
    for (Doctor stAv : data) {}
    HashMap<String, String> headMap = new LinkedHashMap<>();
    headMap.put("username", "用户名");
    headMap.put("password", "密码");
    headMap.put("name", "姓名");
    headMap.put("gender", "性别");
    headMap.put("tele", "电话");
    headMap.put("numb", "编号");
    headMap.put("age", "年龄");
    Collection<Object> dataset = new ArrayList<>(data);
    resp.setHeader("Content-Disposition", "attachment; filename=" + "doctor.xls");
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

