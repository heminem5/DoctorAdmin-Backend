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
/** MADRS量表控制器 关于MADRS量表的增删改查操作都在这 */
@Controller
@RequestMapping("madrs")
public class MadrsController extends BaseController {

  // MADRS量表列表数据
  @RequestMapping("list")
  @ResponseBody
  public ApiResult list(Integer current, Integer size) {
    current = current == null ? 1 : current; // 默认第一页
    size = size == null ? 20 : size; // 默认每页条数
    Map<String, Object> model = new HashMap<>();
    // 获取列表数据
    QueryWrapper<Madrs> queryWrapper = queryWrapper(); // 分页大小
    IPage<Madrs> pageInfo = new Page<Madrs>().setCurrent(current).setSize(size); // 分页大小
    pageInfo = madrsService.page(pageInfo, queryWrapper);
    // 获取到的MADRS量表
    List<Madrs> dataList = pageInfo.getRecords();

    StringBuilder statisticInfo = new StringBuilder();
    // 循环遍历list数据，统计、获取外键数据
    for (Madrs stAv : dataList) {
      // 获取外键数据:患者
      stAv.setCesrFrn(patientService.getById(stAv.getCesr()));
    }

    PagerVO<Madrs> pagerVO = new PagerVO<>(pageInfo); // 可以承载除了page的额外信息
    pagerVO.setStatisticInfo(statisticInfo.toString());
    return successData(pagerVO);
  }

  private QueryWrapper<Madrs> queryWrapper() {
    // 用于存储查询的条件
    QueryWrapper<Madrs> paramMap = new QueryWrapper<>();
    String id = req.getParameter("id");
    paramMap.eq(!StringUtils.isEmpty(id), "id", id);
    String createtimeL = req.getParameter("createtimeL");
    String createtimeR = req.getParameter("createtimeR");
    if (!StringUtils.isEmpty(createtimeL)) {
      paramMap.ge("createtime", DateUtil.strToDate(createtimeL));
    }
    if (!StringUtils.isEmpty(createtimeR)) {
      paramMap.le("createtime", DateUtil.strToDate(createtimeR));
    }
    String cesr = req.getParameter("cesr");
    if (!StringUtils.isEmpty(cesr)) {
      paramMap.eq("cesr", cesr);
    }
    String scoreL = req.getParameter("scoreL");
    String scoreR = req.getParameter("scoreR");
    if (!StringUtils.isEmpty(scoreL)) {
      paramMap.ge("score", Integer.parseInt(scoreL));
    }
    if (!StringUtils.isEmpty(scoreR)) {
      paramMap.le("score", Integer.parseInt(scoreR));
    }
    String jieg = req.getParameter("jieg");
    if (!StringUtils.isEmpty(jieg)) {
      paramMap.like("jieg", jieg);
    }
    // Patient TODO 只能查看 和自己相关的信息！
    if (req.getSession().getAttribute("role").equals("patient")) {
      paramMap.eq(
          "cesr", ((Patient) req.getSession().getAttribute("user")).getId()); // 只能查看和自己相关的内容
    }

    String orderByStr = "id desc"; // 默认根据id降序排序
    // 默认按照id排序
    paramMap.last("order by " + orderByStr);
    return paramMap;
  }

  // MADRS量表详情
  @RequestMapping("detail")
  @ResponseBody
  public ApiResult detail(String id) {
    Madrs entity = madrsService.getById(id);
    // 获取外键数据：患者
    entity.setCesrFrn(patientService.getById(entity.getCesr()));
    return successData(entity);
  }

  // MADRS量表保存
  @RequestMapping("save")
  @ResponseBody
  public ApiResult save(@RequestBody Madrs entityTemp) {
    String id = entityTemp.getId(); // 主键
    Date createtime = entityTemp.getCreatetime(); // 测试时间
    String cesr = entityTemp.getCesr(); // 测试人
    String s1 = entityTemp.getS1(); // 观察到的抑郁
    String s2 = entityTemp.getS2(); // 抑郁主诉
    String s3 = entityTemp.getS3(); // 内心紧张
    String s4 = entityTemp.getS4(); // 睡眠减少
    String s5 = entityTemp.getS5(); // 食欲减退
    String s6 = entityTemp.getS6(); // 注意集中困难
    String s7 = entityTemp.getS7(); // 懒散
    String s8 = entityTemp.getS8(); // 感受不能
    String s9 = entityTemp.getS9(); // 悲观思想
    String s10 = entityTemp.getS10(); // 自杀观念
    Integer score = entityTemp.getScore(); // 总分
    String jieg = entityTemp.getJieg(); // 结果

    // 新增或更新
    boolean res = false;
    if (entityTemp.getId() == null || "".equals(entityTemp.getId())) { // 新增
      id = CommonUtils.newId();
      entityTemp.setId(id);
      createtime = new Date();
      entityTemp.setCreatetime(createtime);
      score = 0;
      entityTemp.setScore(score);
      jieg = "";
      entityTemp.setJieg(jieg);
      // =========添加之前
      score = 0;
      score += Integer.parseInt(s1.substring(0, 1));
      score += Integer.parseInt(s2.substring(0, 1));
      score += Integer.parseInt(s3.substring(0, 1));
      score += Integer.parseInt(s4.substring(0, 1));
      score += Integer.parseInt(s5.substring(0, 1));
      score += Integer.parseInt(s6.substring(0, 1));
      score += Integer.parseInt(s7.substring(0, 1));
      score += Integer.parseInt(s8.substring(0, 1));
      score += Integer.parseInt(s9.substring(0, 1));
      score += Integer.parseInt(s10.substring(0, 1));
      entityTemp.setScore(score);
      // MADRS≥35重度抑郁：35>MADRS≥30中度抑郁：30>MADRS≥22,轻度抑郁：22>MADRS≥12缓解期：MADRS<12。,
      if (score >= 35) jieg = "极度抑郁";
      else if (score >= 30) jieg = "重度抑郁";
      else if (score >= 22) jieg = "中度抑郁";
      else if (score >= 12) jieg = "轻度抑郁";
      else jieg = "缓解期";
      entityTemp.setJieg(jieg);
      // =========添加之前
      res = madrsService.save(entityTemp);
    } else {
      // =========修改之前

      // =========修改之前
      res = madrsService.updateById(entityTemp);
    }
    return res ? ApiResult.successMsg("保存成功") : ApiResult.fail("保存失败"); // 标记保存成功
  }

  // MADRS量表删除
  @RequestMapping("delete")
  @ResponseBody
  public ApiResult delete(String id) {
    Madrs delTemp = madrsService.getById(id);
    // =========删除之前

    // =========删除之前
    // 根据ID删除记录
    boolean res = madrsService.removeById(id);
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
        List<Madrs> list = new ArrayList<>();
        for (Map m : importExcel) {
          Madrs entity = new Madrs();
          entity.setId(CommonUtils.newId());
          entity.setCreatetime(DateUtil.strToDate((String) m.get("测试时间"))); // 时间
          Patient cesr = patientService.getBy("name", (String) m.get("测试人"));
          if (cesr != null) {
            entity.setCesr(cesr.getId());
          }
          entity.setS1((String) m.get("观察到的抑郁"));
          entity.setS2((String) m.get("抑郁主诉"));
          entity.setS3((String) m.get("内心紧张"));
          entity.setS4((String) m.get("睡眠减少"));
          entity.setS5((String) m.get("食欲减退"));
          entity.setS6((String) m.get("注意集中困难"));
          entity.setS7((String) m.get("懒散"));
          entity.setS8((String) m.get("感受不能"));
          entity.setS9((String) m.get("悲观思想"));
          entity.setS10((String) m.get("自杀观念"));
          Integer score = MyUtils.strToInt(((String) m.get("总分")));
          if (score != null) {
            entity.setScore(score);
          }
          entity.setJieg((String) m.get("结果"));
          list.add(entity);
        }
        madrsService.saveBatch(list);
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
    QueryWrapper<Madrs> queryWrapper = queryWrapper();
    List<Madrs> data = madrsService.list(queryWrapper);
    // 循环遍历list数据，统计、获取外键数据
    for (Madrs stAv : data) {
      // 获取外键数据:患者
      stAv.setCesrFrn(patientService.getById(stAv.getCesr()));
      stAv.setCesr(stAv.getCesrFrn().getName());
    }
    HashMap<String, String> headMap = new LinkedHashMap<>();
    headMap.put("createtime", "测试时间");
    headMap.put("cesr", "测试人");
    headMap.put("s1", "观察到的抑郁");
    headMap.put("s2", "抑郁主诉");
    headMap.put("s3", "内心紧张");
    headMap.put("s4", "睡眠减少");
    headMap.put("s5", "食欲减退");
    headMap.put("s6", "注意集中困难");
    headMap.put("s7", "懒散");
    headMap.put("s8", "感受不能");
    headMap.put("s9", "悲观思想");
    headMap.put("s10", "自杀观念");
    headMap.put("score", "总分");
    headMap.put("jieg", "结果");
    Collection<Object> dataset = new ArrayList<>(data);
    resp.setHeader("Content-Disposition", "attachment; filename=" + "madrs.xls");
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

