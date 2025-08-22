package com.mdcms.project.articles.domain;

import com.mdcms.framework.web.domain.BaseEntity;

import java.io.Serializable;

/**
 * 文章编辑器配置对象 article_editor_config
 *
 * @author Davis Yao
 */
public class ArticleEditorConfig extends BaseEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    /** 配置ID（即createBy） */
    private Long id;

    /** 配置内容 */
    private String content;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }
    
    @Override
    public String toString() {
       return "ArticleEditorConfig{" +
               "id=" + id +
               ", content='" + content + '\'' +
               '}';
    }
}