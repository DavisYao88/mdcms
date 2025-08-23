package com.mdcms.project.articles.controller;

import com.mdcms.framework.aspectj.lang.annotation.Log;
import com.mdcms.framework.aspectj.lang.enums.BusinessType;
import com.mdcms.framework.web.controller.BaseController;
import com.mdcms.framework.web.domain.AjaxResult;
import com.mdcms.framework.web.page.TableDataInfo;
import com.mdcms.project.articles.domain.ArticleEditorConfig;
import com.mdcms.project.articles.service.ArticleEditorConfigService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

/**
 * 编辑器配置Controller
 *
 * @author blackmountain
 * @date 2024-11-17
 */
@Api(tags = "编辑器配置管理")
@RestController
@RequestMapping("/articles/editor-config")
public class ArticleEditorConfigController extends BaseController {
    @Autowired
    private ArticleEditorConfigService articleEditorConfigService;

    /**
     * 获取编辑器配置详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return AjaxResult.success(articleEditorConfigService.selectEditorConfigById(id));
    }

    /**
     * 新增编辑器配置
     */
    @Log(title = "新增编辑器配置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult addOrUpdate(@Validated @RequestBody ArticleEditorConfig editorConfig) {
        String createBy = getUserId().toString();
        editorConfig.setCreateBy(createBy);
        editorConfig.setCreateTime(editorConfig.getCreateTime() == null ? new Date() : editorConfig.getCreateTime());
        editorConfig.setUpdateBy(createBy);
        editorConfig.setUpdateTime(new Date());

        long savedConfigId = articleEditorConfigService.saveEditorConfig(editorConfig);
        return AjaxResult.success(savedConfigId);
    }

    /**
     * 删除编辑器配置
     */
    @Log(title = "删除编辑器配置", businessType = BusinessType.DELETE)
    @DeleteMapping("/{id}")
    public AjaxResult remove(@PathVariable Long id) {
        return toAjax(articleEditorConfigService.deleteEditorConfigById(id));
    }
}