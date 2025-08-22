package com.mdcms.project.articles.service;

import com.mdcms.project.articles.domain.ArticleEditorConfig;

/**
 * 文章编辑器配置Service接口
 *
 * @author Davis Yao
 */
public interface ArticleEditorConfigService {
    
    /**
     * 新增或更新配置
     * 
     * @param config 配置对象
     * @return 新增时返回ID，更新时返回影响行数
     */
    long saveOrUpdateConfig(ArticleEditorConfig config);

    /**
     * 根据ID查询配置
     * 
     * @param id 配置ID
     * @return 配置对象
     */
    ArticleEditorConfig selectEditorConfigById(Long id);
    
    /**
     * 保存配置
     * 
     * @param editorConfig 配置对象
     * @return 新增时返回ID，更新时返回影响行数
     */
    long saveEditorConfig(ArticleEditorConfig editorConfig);
    
    /**
     * 根据ID删除配置
     * 
     * @param id 配置ID
     * @return 结果
     */
    int deleteEditorConfigById(Long id);
}