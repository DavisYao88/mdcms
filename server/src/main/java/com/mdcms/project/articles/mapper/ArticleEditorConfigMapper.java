package com.mdcms.project.articles.mapper;

import com.mdcms.project.articles.domain.ArticleEditorConfig;

/**
 * 文章编辑器配置Mapper接口
 *
 * @author Davis Yao
 */
public interface ArticleEditorConfigMapper {
    
    /**
     * 查询配置
     * 
     * @param id 配置ID（即createBy）
     * @return 配置对象
     */
    ArticleEditorConfig selectConfigById(Long id);
    
    /**
     * 新增配置
     * 
     * @param config 配置对象
     * @return 结果
     */
    int insertConfig(ArticleEditorConfig config);
    
    /**
     * 更新配置
     * 
     * @param config 配置对象
     * @return 结果
     */
    int updateConfig(ArticleEditorConfig config);
    
    /**
     * 删除配置
     * 
     * @param id 配置ID
     * @return 结果
     */
    int deleteConfigById(String id);
}