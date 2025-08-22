package com.mdcms.project.articles.service.impl;

import com.mdcms.project.articles.domain.ArticleEditorConfig;
import com.mdcms.project.articles.mapper.ArticleEditorConfigMapper;
import com.mdcms.project.articles.service.ArticleEditorConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 文章编辑器配置服务实现
 *
 * @author Davis Yao
 */
@Service
public class ArticleEditorConfigServiceImpl implements ArticleEditorConfigService {
    
    @Autowired
    private ArticleEditorConfigMapper articleEditorConfigMapper;
    
    /**
     * 新增或更新配置
     */
    @Override
    public long saveOrUpdateConfig(ArticleEditorConfig config) {
        // 先根据ID查询是否存在配置
        ArticleEditorConfig existingConfig = articleEditorConfigMapper.selectConfigById(config.getId());
        
        if (config.getId() == null || existingConfig == null) {
            // 如果ID为空或者不存在则调用mapper中的新增方法
            int result = articleEditorConfigMapper.insertConfig(config);
            // 返回新插入记录的ID
            return config.getId();
        } else {
            // 如果存在则调用mapper中的更新方法
            return articleEditorConfigMapper.updateConfig(config);
        }
    }

    
    /**
     * 根据ID查询配置
     */
    @Override
    public ArticleEditorConfig selectEditorConfigById(Long id) {
        // 将Long类型的id转换为String类型
        return articleEditorConfigMapper.selectConfigById(id);
    }
    
    /**
     * 保存配置
     */
    @Override
    public long saveEditorConfig(ArticleEditorConfig editorConfig) {
        // 调用已有的saveOrUpdateConfig方法
        return saveOrUpdateConfig(editorConfig);
    }
    
    /**
     * 根据ID删除配置
     */
    @Override
    public int deleteEditorConfigById(Long id) {
        // 调用Mapper中的删除方法
        return articleEditorConfigMapper.deleteConfigById(id.toString());
    }
}