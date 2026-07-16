package com.codeying.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.codeying.component.ApiResult;
import com.codeying.entity.Fmri;
import com.codeying.entity.LoginUser;
import com.codeying.entity.Patient;
import com.codeying.service.FmriService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@RequestMapping("/fmri")
public class FmriController extends BaseController {

    @Autowired
    private FmriService fmriService;

    /**
     * 获取指定患者的全部 fMRI 识别记录（含详细字段）。
     * 如果当前登录用户是患者，则强制使用其自身ID。
     */
    @GetMapping("/listByPatient")
    @ResponseBody
    public ApiResult listByPatient(@RequestParam(value = "patientId", required = false) String patientId) {
        // 患者角色强制使用自身ID
        if ("patient".equals(role())) {
            LoginUser user = getCurrentUser();
            if (user != null) {
                patientId = user.getId();
            }
        }

        if (patientId == null || "".equals(patientId.trim())) {
            return fail("patientId不能为空");
        }

        QueryWrapper<Fmri> wrapper = new QueryWrapper<>();
        wrapper.eq("huanz", patientId);
        wrapper.last("order by createtime desc, id desc");

        List<Fmri> list = fmriService.list(wrapper);

        // 仅返回必要字段，避免臃肿与敏感信息泄露
        List<Object> simpleList = new java.util.ArrayList<>();
        for (Fmri item : list) {
            java.util.Map<String, Object> m = new java.util.LinkedHashMap<>();
            m.put("id", item.getId());
            m.put("huanz", item.getHuanz());
            m.put("image", item.getImage());
            m.put("status", item.getStatus());
            m.put("resultLabel", item.getResultLabel());
            m.put("resultScore", item.getResultScore());
            m.put("createtime", item.getCreatetime());
            m.put("finishtime", item.getFinishtime());
            simpleList.add(m);
        }
        return successData(simpleList);
    }
}
