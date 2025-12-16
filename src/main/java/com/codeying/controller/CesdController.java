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
/** CES-D量表控制器 关于CES-D量表的增删改查操作都在这 */
@Controller
@RequestMapping("cesd")
public class CesdController extends BaseController {

  // CES-D量表列表数据
  @RequestMapping("list")
  @ResponseBody
  public ApiResult list(Integer current, Integer size) {
    current = current == null ? 1 : current; // 默认第一页
    size = size == null ? 20 : size; // 默认每页条数
    Map<String, Object> model = new HashMap<>();
    // 获取列表数据
    QueryWrapper<Cesd> queryWrapper = queryWrapper(); // 分页大小
    IPage<Cesd> pageInfo = new Page<Cesd>().setCurrent(current).setSize(size); // 分页大小
    pageInfo = cesdService.page(pageInfo, queryWrapper);
    // 获取到的CES-D量表
    List<Cesd> dataList = pageInfo.getRecords();

    StringBuilder statisticInfo = new StringBuilder();
    // 循环遍历list数据，统计、获取外键数据
    for (Cesd stAv : dataList) {
      // 获取外键数据:患者
      stAv.setCesrFrn(patientService.getById(stAv.getCesr()));
    }

    PagerVO<Cesd> pagerVO = new PagerVO<>(pageInfo); // 可以承载除了page的额外信息
    pagerVO.setStatisticInfo(statisticInfo.toString());
    return successData(pagerVO);
  }

  private QueryWrapper<Cesd> queryWrapper() {
    // 用于存储查询的条件
    QueryWrapper<Cesd> paramMap = new QueryWrapper<>();
    String id = req.getParameter("id");
    paramMap.eq(!StringUtils.isEmpty(id), "id", id);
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

  // CES-D量表详情
  @RequestMapping("detail")
  @ResponseBody
  public ApiResult detail(String id) {
    Cesd entity = cesdService.getById(id);
    // 获取外键数据：患者
    entity.setCesrFrn(patientService.getById(entity.getCesr()));
    return successData(entity);
  }

  // CES-D量表保存
  @RequestMapping("save")
  @ResponseBody
  public ApiResult save(@RequestBody Cesd entityTemp) {
    String id = entityTemp.getId(); // 主键
    Date createtime = entityTemp.getCreatetime(); // 测试时间
    String cesr = entityTemp.getCesr(); // 测试人
    String s1 = entityTemp.getS1(); // 因小事而烦恼
    String s2 = entityTemp.getS2(); // 不想吃东西胃口差
    String s3 = entityTemp.getS3(); // 即时有人帮仍苦闷
    String s4 = entityTemp.getS4(); // 觉得不如多数人好
    String s5 = entityTemp.getS5(); // 做事无法集中注意
    String s6 = entityTemp.getS6(); // 感到情绪低落
    String s7 = entityTemp.getS7(); // 做任何事都很费力
    String s8 = entityTemp.getS8(); // 感觉前途没有希望
    String s9 = entityTemp.getS9(); // 我的生活是失败的
    String s10 = entityTemp.getS10(); // 感到害怕
    String s11 = entityTemp.getS11(); // 睡眠不好
    String s12 = entityTemp.getS12(); // 感到不高兴
    String s13 = entityTemp.getS13(); // 比平时说话要少
    String s14 = entityTemp.getS14(); // 感到孤单
    String s15 = entityTemp.getS15(); // 人们对我不太好
    String s16 = entityTemp.getS16(); // 生活没有意思
    String s17 = entityTemp.getS17(); // 我曾哭泣
    String s18 = entityTemp.getS18(); // 我感到忧愁
    String s19 = entityTemp.getS19(); // 感到人们不喜欢我
    String s20 = entityTemp.getS20(); // 无法继续生活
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

      score+=Integer.parseInt(s1 .substring(0,1));
      score+=Integer.parseInt(s2 .substring(0,1));
      score+=Integer.parseInt(s3 .substring(0,1));
      score+=Integer.parseInt(s4 .substring(0,1));
      score+=Integer.parseInt(s5 .substring(0,1));
      score+=Integer.parseInt(s6 .substring(0,1));
      score+=Integer.parseInt(s7 .substring(0,1));
      score+=Integer.parseInt(s8 .substring(0,1));
      score+=Integer.parseInt(s9 .substring(0,1));
      score+=Integer.parseInt(s10 .substring(0,1));
      score+=Integer.parseInt(s11 .substring(0,1));
      score+=Integer.parseInt(s12 .substring(0,1));
      score+=Integer.parseInt(s13 .substring(0,1));
      score+=Integer.parseInt(s14 .substring(0,1));
      score+=Integer.parseInt(s15 .substring(0,1));
      score+=Integer.parseInt(s16 .substring(0,1));
      score+=Integer.parseInt(s17 .substring(0,1));
      score+=Integer.parseInt(s18 .substring(0,1));
      score+=Integer.parseInt(s19 .substring(0,1));
      score+=Integer.parseInt(s20 .substring(0,1));
      entityTemp.setScore(score-20);
      if(score<15){
        entityTemp.setJieg("无抑郁症状");
      }else if(score <20){
        entityTemp.setJieg("可能有抑郁症状");
      }else{
        entityTemp.setJieg("肯定是有抑郁症状，建议看心理医生");
      }

      // =========添加之前
      res = cesdService.save(entityTemp);
    } else {
      // =========修改之前

      // =========修改之前
      res = cesdService.updateById(entityTemp);
    }
    return res ? ApiResult.successMsg("保存成功") : ApiResult.fail("保存失败"); // 标记保存成功
  }

  // CES-D量表删除
  @RequestMapping("delete")
  @ResponseBody
  public ApiResult delete(String id) {
    Cesd delTemp = cesdService.getById(id);
    // =========删除之前

    // =========删除之前
    // 根据ID删除记录
    boolean res = cesdService.removeById(id);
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
        List<Cesd> list = new ArrayList<>();
        for (Map m : importExcel) {
          Cesd entity = new Cesd();
          entity.setId(CommonUtils.newId());
          entity.setCreatetime(DateUtil.strToDate((String) m.get("测试时间"))); // 时间
          Patient cesr = patientService.getBy("name", (String) m.get("测试人"));
          if (cesr != null) {
            entity.setCesr(cesr.getId());
          }
          entity.setS1((String) m.get("因小事而烦恼"));
          entity.setS2((String) m.get("不想吃东西胃口差"));
          entity.setS3((String) m.get("即时有人帮仍苦闷"));
          entity.setS4((String) m.get("觉得不如多数人好"));
          entity.setS5((String) m.get("做事无法集中注意"));
          entity.setS6((String) m.get("感到情绪低落"));
          entity.setS7((String) m.get("做任何事都很费力"));
          entity.setS8((String) m.get("感觉前途没有希望"));
          entity.setS9((String) m.get("我的生活是失败的"));
          entity.setS10((String) m.get("感到害怕"));
          entity.setS11((String) m.get("睡眠不好"));
          entity.setS12((String) m.get("感到不高兴"));
          entity.setS13((String) m.get("比平时说话要少"));
          entity.setS14((String) m.get("感到孤单"));
          entity.setS15((String) m.get("人们对我不太好"));
          entity.setS16((String) m.get("生活没有意思"));
          entity.setS17((String) m.get("我曾哭泣"));
          entity.setS18((String) m.get("我感到忧愁"));
          entity.setS19((String) m.get("感到人们不喜欢我"));
          entity.setS20((String) m.get("无法继续生活"));
          Integer score = MyUtils.strToInt(((String) m.get("总分")));
          if (score != null) {
            entity.setScore(score);
          }
          entity.setJieg((String) m.get("结果"));
          list.add(entity);
        }
        cesdService.saveBatch(list);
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
    QueryWrapper<Cesd> queryWrapper = queryWrapper();
    List<Cesd> data = cesdService.list(queryWrapper);
    // 循环遍历list数据，统计、获取外键数据
    for (Cesd stAv : data) {
      // 获取外键数据:患者
      stAv.setCesrFrn(patientService.getById(stAv.getCesr()));
      stAv.setCesr(stAv.getCesrFrn().getName());
    }
    HashMap<String, String> headMap = new LinkedHashMap<>();
    headMap.put("createtime", "测试时间");
    headMap.put("cesr", "测试人");
    headMap.put("s1", "因小事而烦恼");
    headMap.put("s2", "不想吃东西胃口差");
    headMap.put("s3", "即时有人帮仍苦闷");
    headMap.put("s4", "觉得不如多数人好");
    headMap.put("s5", "做事无法集中注意");
    headMap.put("s6", "感到情绪低落");
    headMap.put("s7", "做任何事都很费力");
    headMap.put("s8", "感觉前途没有希望");
    headMap.put("s9", "我的生活是失败的");
    headMap.put("s10", "感到害怕");
    headMap.put("s11", "睡眠不好");
    headMap.put("s12", "感到不高兴");
    headMap.put("s13", "比平时说话要少");
    headMap.put("s14", "感到孤单");
    headMap.put("s15", "人们对我不太好");
    headMap.put("s16", "生活没有意思");
    headMap.put("s17", "我曾哭泣");
    headMap.put("s18", "我感到忧愁");
    headMap.put("s19", "感到人们不喜欢我");
    headMap.put("s20", "无法继续生活");
    headMap.put("score", "总分");
    headMap.put("jieg", "结果");
    Collection<Object> dataset = new ArrayList<>(data);
    resp.setHeader("Content-Disposition", "attachment; filename=" + "cesd.xls");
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

