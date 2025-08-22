package com.mdcms.project.articles.domain.vo;

import com.mdcms.framework.web.domain.BaseEntity;
import com.mdcms.project.articles.domain.ArticleDocumentHistory;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 文档详情视图对象
 *
 * @author Davis Yao
 */
public class ArticleDocumentVo extends BaseArticleVo implements Serializable {
    private static final long serialVersionUID = 1L;

    /** 文档ID */
    private String id;

    /** 标题 */
    private String title;

    /** 父级ID */
    private String parentId;

    /** 父级标题 */
    private String parentTitle;


    /** 排序字段 */
    private Integer sort;

    /** 是否折叠 */
    private Boolean collapsed = false;

    /** 内容 */
    private String content;

    /** 历史版本 */
    private List<ArticleDocumentHistoryVo> history;

    /** 状态（0正常 1删除 2禁用） */
    private String status;

    /**
     * 无参构造方法
     */
    public ArticleDocumentVo() {}


    /**
     * 获取文档ID
     * @return 文档ID
     */
    public String getId() {
        return id;
    }

    /**
     * 设置文档ID
     * @param id 文档ID
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * 获取标题
     * @return 标题
     */
    public String getTitle() {
        return title;
    }

    /**
     * 设置标题
     * @param title 标题
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * 获取父级ID
     * @return 父级ID
     */
    public String getParentId() { return parentId;}

    /**
     *  设置父级ID
     * @param parentId 父级ID
     */
    public void setParentId(String parentId) { this.parentId = parentId;}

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
     * 获取排序字段
     * @return 排序字段
     */
    public Integer getSort() { return sort; }

    /**
     * 设置排序字段
     * @param sort 排序字段
     */
    public void setSort(Integer sort) { this.sort = sort; }

    /**
     * 获取是否折叠
     * @return 是否折叠
     */
    public Boolean getCollapsed() { return collapsed; }

    /**
     * 设置是否折叠
     * @param collapsed 是否折叠
     */
    public void setCollapsed(Boolean collapsed) { this.collapsed = collapsed; }

    /**
     * 获取内容
     * @return 内容
     */
    public String getContent() {
        return content;
    }

    /**
     * 设置内容
     * @param content 内容
     */
    public void setContent(String content) {
        this.content = content;
    }

    /**
     * 获取历史版本
     *
     * @return 历史版本
     */
    public List<ArticleDocumentHistoryVo> getHistory() {
        return history;
    }

    /**
     * 设置历史版本
     * @param history 历史版本
     */
    public void setHistory(List<ArticleDocumentHistoryVo> history) {
        this.history = history;
    }

    /**
     * 获取状态
     * @return 状态
     */
    public String getStatus() {
        return status;
    }
    /**
     * 设置状态
     * @param status 状态
     */
    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "ArticleDocumentVo{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", history=" + history +
                ", createTime=" + getCreateTime() +
                ", updateTime=" + getUpdateTime() +
                ", status='" + status + '\'' +
                ", parentId='" + parentId + '\'' +
                ", parentTitle='" + parentTitle + '\'' +
                ", sort='" + sort + '\'' +
                '}';
    }
}