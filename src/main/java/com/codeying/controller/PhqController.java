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
/** PHQ量表控制器 关于PHQ量表的增删改查操作都在这 */
@Controller
@RequestMapping("phq")
public class PhqController extends BaseController {

  // PHQ量表列表数据
  @RequestMapping("list")
  @ResponseBody
  public ApiResult list(Integer current, Integer size) {
    current = current == null ? 1 : current; // 默认第一页
    size = size == null ? 20 : size; // 默认每页条数
    Map<String, Object> model = new HashMap<>();
    // 获取列表数据
    QueryWrapper<Phq> queryWrapper = queryWrapper(); // 分页大小
    IPage<Phq> pageInfo = new Page<Phq>().setCurrent(current).setSize(size); // 分页大小
    pageInfo = phqService.page(pageInfo, queryWrapper);
    // 获取到的PHQ量表
    List<Phq> dataList = pageInfo.getRecords();

    // 定义需要统计的字段
    double sumscore = 0;

    StringBuilder statisticInfo = new StringBuilder();
    // 循环遍历list数据，统计、获取外键数据
    for (Phq stAv : dataList) {
      // 获取外键数据:患者
      stAv.setCesrFrn(patientService.getById(stAv.getCesr()));
      if (stAv.getScore() != null) sumscore += stAv.getScore();
    }

    if (dataList.size() > 0) {
      statisticInfo
          .append("总分平均：")
          .append(String.format("%.2f", sumscore / dataList.size()))
          .append("; ");
    }
    PagerVO<Phq> pagerVO = new PagerVO<>(pageInfo); // 可以承载除了page的额外信息
    pagerVO.setStatisticInfo(statisticInfo.toString());
    return successData(pagerVO);
  }

  private QueryWrapper<Phq> queryWrapper() {
    // 用于存储查询的条件
    QueryWrapper<Phq> paramMap = new QueryWrapper<>();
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

  // PHQ量表详情
  @RequestMapping("detail")
  @ResponseBody
  public ApiResult detail(String id) {
    Phq entity = phqService.getById(id);
    // 获取外键数据：患者
    entity.setCesrFrn(patientService.getById(entity.getCesr()));
    return successData(entity);
  }

  // PHQ量表保存
  @RequestMapping("save")
  @ResponseBody
  public ApiResult save(@RequestBody Phq entityTemp) {
    String id = entityTemp.getId(); // 主键
    Date createtime = entityTemp.getCreatetime(); // 测试时间
    String cesr = entityTemp.getCesr(); // 测试人
    String s1 = entityTemp.getS1(); // 做事提不起劲没兴趣
    String s2 = entityTemp.getS2(); // 感到心情低落沮丧
    String s3 = entityTemp.getS3(); // 入睡难睡不安稳
    String s4 = entityTemp.getS4(); // 感觉疲倦没活力
    String s5 = entityTemp.getS5(); // 食欲不振或吃太多
    String s6 = entityTemp.getS6(); // 觉得自己很糟
    String s7 = entityTemp.getS7(); // 对事物专注有困难
    String s8 = entityTemp.getS8(); // 动作或说话速度缓
    String s9 = entityTemp.getS9(); // 有死或伤害自己的念头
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
      entityTemp.setScore(score);
      // 0-4分：没有忧郁症                             (注意自我保重)
      // 5-9分：可能有轻微忧郁症   (建议咨询心理医生或心理医学工作者)
      // 10-14分：可能有中度忧郁症 (最好咨询心理医生或心理医学工作者)
      // 15-19分：可能有中重度忧郁症   (建议咨询心理医生或精神科医生)
      // 20-27分：可能有重度忧郁症     (一定要看心理医生或精神科医生)
      // 2.核心项目分
      // 项目1、项目4、项目9，任何一题得分>1（即选择2、3），需要关注；项目1、项目4，代表着抑郁的核心症状；
      // 项目9代表有自伤意念。
      if (score >= 20) jieg = "可能有重度忧郁症(一定要看心理医生或精神科医生)";
      else if (score >= 15) jieg = "可能有中重度忧郁症(建议咨询心理医生或精神科医生)";
      else if (score >= 10) jieg = "可能有中度忧郁症 (最好咨询心理医生或心理医学工作者)";
      else if (score >= 5) jieg = "可能有轻微忧郁症   (建议咨询心理医生或心理医学工作者)";
      else jieg = "没有忧郁症";
      entityTemp.setJieg(jieg);
      // =========添加之前
      res = phqService.save(entityTemp);
    } else {
      // =========修改之前

      // =========修改之前
      res = phqService.updateById(entityTemp);
    }
    return res ? ApiResult.successMsg("保存成功") : ApiResult.fail("保存失败"); // 标记保存成功
  }

  // PHQ量表删除
  @RequestMapping("delete")
  @ResponseBody
  public ApiResult delete(String id) {
    Phq delTemp = phqService.getById(id);
    // =========删除之前

    // =========删除之前
    // 根据ID删除记录
    boolean res = phqService.removeById(id);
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
        List<Phq> list = new ArrayList<>();
        for (Map m : importExcel) {
          Phq entity = new Phq();
          entity.setId(CommonUtils.newId());
          entity.setCreatetime(DateUtil.strToDate((String) m.get("测试时间"))); // 时间
          Patient cesr = patientService.getBy("name", (String) m.get("测试人"));
          if (cesr != null) {
            entity.setCesr(cesr.getId());
          }
          entity.setS1((String) m.get("做事提不起劲没兴趣"));
          entity.setS2((String) m.get("感到心情低落沮丧"));
          entity.setS3((String) m.get("入睡难睡不安稳"));
          entity.setS4((String) m.get("感觉疲倦没活力"));
          entity.setS5((String) m.get("食欲不振或吃太多"));
          entity.setS6((String) m.get("觉得自己很糟"));
          entity.setS7((String) m.get("对事物专注有困难"));
          entity.setS8((String) m.get("动作或说话速度缓"));
          entity.setS9((String) m.get("有死或伤害自己的念头"));
          Integer score = MyUtils.strToInt(((String) m.get("总分")));
          if (score != null) {
            entity.setScore(score);
          }
          entity.setJieg((String) m.get("结果"));
          list.add(entity);
        }
        phqService.saveBatch(list);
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
    QueryWrapper<Phq> queryWrapper = queryWrapper();
    List<Phq> data = phqService.list(queryWrapper);
    // 循环遍历list数据，统计、获取外键数据
    for (Phq stAv : data) {
      // 获取外键数据:患者
      stAv.setCesrFrn(patientService.getById(stAv.getCesr()));
      stAv.setCesr(stAv.getCesrFrn().getName());
    }
    HashMap<String, String> headMap = new LinkedHashMap<>();
    headMap.put("createtime", "测试时间");
    headMap.put("cesr", "测试人");
    headMap.put("s1", "做事提不起劲没兴趣");
    headMap.put("s2", "感到心情低落沮丧");
    headMap.put("s3", "入睡难睡不安稳");
    headMap.put("s4", "感觉疲倦没活力");
    headMap.put("s5", "食欲不振或吃太多");
    headMap.put("s6", "觉得自己很糟");
    headMap.put("s7", "对事物专注有困难");
    headMap.put("s8", "动作或说话速度缓");
    headMap.put("s9", "有死或伤害自己的念头");
    headMap.put("score", "总分");
    headMap.put("jieg", "结果");
    Collection<Object> dataset = new ArrayList<>(data);
    resp.setHeader("Content-Disposition", "attachment; filename=" + "phq.xls");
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

