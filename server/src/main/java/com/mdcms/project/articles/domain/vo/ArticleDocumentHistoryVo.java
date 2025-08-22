package com.mdcms.project.articles.domain.vo;

import com.mdcms.framework.web.domain.BaseEntity;
import java.io.Serializable;
import java.util.Date;

/**
 * 文档历史版本VO对象 article_document_history
 *
 * @author Davis Yao
 */
public class ArticleDocumentHistoryVo extends BaseArticleVo implements Serializable {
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

    /** 创建者 */
    private String createBy;

    /** 创建时间 */
    private Date createTime;

    /** 更新者 */
    private String updateBy;

    /** 更新时间 */
    private Date updateTime;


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
    public void setDocumentId(String documentId) {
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

    /**
     * 获取创建者
     * @return 创建者
     */
    public String getCreateBy() {
        return createBy;
    }

    /**
     * 设置创建者
     * @param createBy 创建者
     */
    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }

    /**
     * 获取创建时间
     * @return 创建时间
     */
    public Date getCreateTime() {
        return createTime;
    }

    /**
     * 设置创建时间
     * @param createTime 创建时间
     */
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    /**
     * 获取更新者
     * @return 更新者
     */
    public String getUpdateBy() {
        return updateBy;
    }

    /**
     * 设置更新者
     * @param updateBy 更新者
     */
    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy;
    }

    /**
     * 获取更新时间
     * @return 更新时间
     */
    public Date getUpdateTime() {
        return updateTime;
    }

    /**
     * 设置更新时间
     * @param updateTime 更新时间
     */
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    @Override
    public String toString() {
        return "ArticleDocumentHistoryVo{" +
                "id=" + id +
                ", documentId='" + documentId + '\'' +
                ", historyId='" + historyId + '\'' +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", parentId='" + parentId + '\'' +
                ", parentTitle='" + parentTitle + '\'' +
                ", sort=" + sort +
                ", createBy='" + createBy + '\'' +
                ", createTime=" + createTime +
                ", updateBy='" + updateBy + '\'' +
                ", updateTime=" + updateTime +
                '}';
    }
}