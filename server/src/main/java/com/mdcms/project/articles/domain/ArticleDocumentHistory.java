package com.mdcms.project.articles.domain;

import com.mdcms.framework.web.domain.BaseEntity;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 文档历史版本对象 article_document_history
 *
 * @author Davis Yao
 */
public class ArticleDocumentHistory extends BaseEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    /** 主键Id */
    private Long id;

    /** 文档ID */
    private String documentId;

    /** 历史版本ID（UUID或自增） */
    private String historyId;

    /** 历史标题 */
    private String title;

    /** 历史内容 */
    private String content;



    /** 父级ID */
    private String parentId;

    /** 排序字段 */
    private Integer sort;

    /** 父级标题 */
    private String parentTitle;

    /**
     * 无参构造方法
     */
    public ArticleDocumentHistory() {
    }

    /**
     * 获取文档ID
     * @return 文档ID
     */
    public String getDocumentId() {
        return documentId;
    }

    /**
     * 设置文档ID
     * @param documentId 文档ID
     */
    public void setDocumentId(String  documentId) {
        this.documentId = documentId;
    }

    /**
     * 获取历史版本ID
     *
     * @return 历史版本ID
     */
    public String getHistoryId() {
        return historyId;
    }

    /**
     * 设置历史版本ID
     * @param historyId 历史版本ID
     */
    public void setHistoryId(String historyId) {
        this.historyId = historyId;
    }

    /**
     * 获取历史标题
     * @return 历史标题
     */
    public String getTitle() {
        return title;
    }

    /**
     * 设置历史标题
     * @param title 历史标题
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * 获取历史内容
     * @return 历史内容
     */
    public String getContent() {
        return content;
    }

    /**
     * 设置历史内容
     * @param content 历史内容
     */
    public void setContent(String content) {
        this.content = content;
    }



    /**
     * 获取父级ID
     * @return 父级ID
     */
    public String getParentId() { 
        return parentId;
    }

    /**
     * 设置父级ID
     * @param parentId 父级ID
     */
    public void setParentId(String parentId) { 
        this.parentId = parentId;
    }



    /**
     * 获取排序字段
     * @return 排序字段
     */
    public Integer getSort() {
        return sort;
    }

    /**
     * 设置排序字段
     * @param sort 排序字段
     */
    public void setSort(Integer sort) {
        this.sort = sort;
    }

    /**
     * 获取父级标题
     * @return 父级标题
     */
    public String getParentTitle() {
        return parentTitle;
    }

    /**
     * 设置父级标题
     * @param parentTitle 父级标题
     */
    public void setParentTitle(String parentTitle) {
        this.parentTitle = parentTitle;
    }

    /**
     * 获取主键Id
     * @return 主键Id
     */
    public Long getId() {
        return id;
    }

    /**
     * 设置主键Id
     * @param id 主键Id
     */
    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "ArticleDocumentHistory{" +
                "id=" + id +
                ", documentId=" + documentId +
                ", historyId='" + historyId + '\'' +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", createBy=" + getCreateBy() +
                ", createTime=" + getCreateTime() +
                ", updateBy=" + getUpdateBy() +
                ", updateTime=" + getUpdateTime() +
                ", parentId=" + parentId +
                ", parentTitle=" + parentTitle +
                ", sort=" + sort +
                '}';
    }
}