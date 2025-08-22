package com.mdcms.project.articles.domain;

import com.mdcms.framework.web.domain.BaseEntity;
import java.io.Serializable;
import java.util.Date;

/**
 * 文章文档对象 article_document
 *
 * @author Davis Yao
 */
public class ArticleDocument extends BaseEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    /** 文档ID */
    private String id;

    /** 目录ID */
    private String parentId;

    /** 文档标题 */
    private String title;

    /** 排序字段 */
    private Integer sort;

    /** 是否折叠 */
    private Boolean collapsed = false;

    /** 状态（0正常 1删除 2禁用） */
    private String status = "0";

    /** 创建者姓名 */
    private String createByName;

    /** 更新者姓名 */
    private String updateByName;

    /** 父级标题 */
    private String parentTitle;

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


    public String  getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getParentId() { return parentId; }
    public void setParentId(String parentId) { this.parentId = parentId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Integer getSort() { return sort; }
    public void setSort(Integer sort) { this.sort = sort; }

    public Boolean getCollapsed() { return collapsed; }
    public void setCollapsed(Boolean collapsed) { this.collapsed = collapsed; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getCreateByName() {
        return createByName;
    }

    public void setCreateByName(String createByName) {
        this.createByName = createByName;
    }

    public String getUpdateByName() {
        return updateByName;
    }

    public void setUpdateByName(String updateByName) {
        this.updateByName = updateByName;
    }

    @Override
    public String toString() {
        return "ArticleDocument{" +
                "id=" + id +
                ", parentId=" + parentId +
                ", title='" + title + '\'' +
                ", parentTitle='" + parentTitle + '\'' +
                ", sort='" + sort + '\'' +
                ", collapsed='" + collapsed + '\'' +
                ", status='" + status + '\'' +
                ", createBy=" + getCreateBy() +
                ", createByName='" + createByName + '\'' +
                ", createTime=" + getCreateTime() +
                ", updateBy=" + getUpdateBy() +
                ", updateByName='" + updateByName + '\'' +
                ", updateTime=" + getUpdateTime() +
                '}';
    }
}