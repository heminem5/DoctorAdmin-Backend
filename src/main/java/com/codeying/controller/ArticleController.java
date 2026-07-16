package com.codeying.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.codeying.component.ApiResult;
import com.codeying.component.utils.CommonUtils;
import com.codeying.entity.Article;
import com.codeying.entity.LoginUser;
import com.codeying.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/article")
public class ArticleController extends BaseController {

    @Autowired
    private ArticleService articleService;

    /**
     * 管理端：分页列表
     */
    @GetMapping("/list")
    @ResponseBody
    public ApiResult list(Integer current, Integer size) {
        current = current == null ? 1 : current;
        size = size == null ? 20 : size;
        QueryWrapper<Article> wrapper = buildAdminQuery();
        IPage<Article> page = new Page<Article>().setCurrent(current).setSize(size);
        page = articleService.page(page, wrapper);
        return successData(page);
    }

    /**
     * 管理端：详情
     */
    @GetMapping("/detail")
    @ResponseBody
    public ApiResult detail(String id) {
        Article article = articleService.getById(id);
        if (article == null) return fail("记录不存在");
        return successData(article);
    }

    /**
     * 管理端：保存（新增/更新）
     */
    @PostMapping("/save")
    @ResponseBody
    public ApiResult save(@RequestBody Article body) {
        // 简单的管理员校验
        if (!"admin".equals(role())) {
            return fail("无权限");
        }
        Date now = new Date();
        if (StringUtils.isEmpty(body.getId())) {
            body.setId(CommonUtils.newId());
            body.setCreatetime(now);
        }
        body.setUpdatetime(now);
        boolean ok = articleService.saveOrUpdate(body);
        return ok ? successMsg("保存成功") : fail("保存失败");
    }

    /**
     * 管理端：删除
     */
    @PostMapping("/delete")
    @ResponseBody
    public ApiResult delete(String id) {
        if (!"admin".equals(role())) {
            return fail("无权限");
        }
        boolean ok = articleService.removeById(id);
        return ok ? success() : fail("删除失败");
    }

    /**
     * 小程序端：公开列表（仅 ONLINE），支持简单分页
     */
    @GetMapping("/pub/list")
    @ResponseBody
    public ApiResult pubList(Integer current, Integer size) {
        current = current == null ? 1 : current;
        size = size == null ? 20 : size;
        QueryWrapper<Article> wrapper = new QueryWrapper<>();
        wrapper.eq("status", "ONLINE");
        wrapper.select("id", "title", "summary", "cover", "tags", "createtime", "updatetime");
        wrapper.last("order by updatetime desc, createtime desc, id desc");
        IPage<Article> page = new Page<Article>().setCurrent(current).setSize(size);
        page = articleService.page(page, wrapper);
        return successData(page);
    }

    /**
     * 小程序端：公开详情（仅 ONLINE）
     */
    @GetMapping("/pub/detail")
    @ResponseBody
    public ApiResult pubDetail(String id) {
        Article article = articleService.getById(id);
        if (article == null || !"ONLINE".equals(article.getStatus())) {
            return fail("记录不存在或未上线");
        }
        return successData(article);
    }

    private QueryWrapper<Article> buildAdminQuery() {
        QueryWrapper<Article> wrapper = new QueryWrapper<>();
        String id = req.getParameter("id");
        wrapper.eq(!StringUtils.isEmpty(id), "id", id);
        String title = req.getParameter("title");
        wrapper.like(!StringUtils.isEmpty(title), "title", title);
        String status = req.getParameter("status");
        wrapper.eq(!StringUtils.isEmpty(status), "status", status);
        String tags = req.getParameter("tags");
        wrapper.like(!StringUtils.isEmpty(tags), "tags", tags);
        wrapper.last("order by updatetime desc, createtime desc, id desc");
        return wrapper;
    }
}
