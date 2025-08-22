package com.mdcms.project.articles.mapper;

import com.mdcms.project.articles.domain.ArticleDocument;
import java.util.List;

import com.mdcms.project.articles.domain.vo.ArticleDocumentVo;
import org.apache.ibatis.annotations.Param;

/**
 * 文章文档Mapper接口
 *
 * @author Davis Yao
 */
public interface ArticleDocumentMapper {

    /**
     * 查询文档详情
     * @param id 文档ID
     * @return 文档对象
     */
    ArticleDocument selectDocumentById(String id);

    /**
     * 新增文档
     * @param document 文档对象
     * @return 结果
     */
    int insertDocument(ArticleDocumentVo document);

    /**
     * 修改文档
     * @param document 文档对象
     * @return 结果
     */
    int updateDocument(ArticleDocumentVo document);

    /**
     * 逻辑删除文档
     * @param id 文档ID
     * @return 结果
     */
    int deleteDocumentById(String id);


    /**
    /**
     * 查询文档列表
     *
     * @param document 文档对象
     * @return 文档列表
     */
    List<ArticleDocument> selectDocumentList(ArticleDocumentVo document);

    /**
     * 查询本周新增文档数
     * @param weekStartDate 本周开始时间
     * @param document 文档对象，用于传递数据权限参数
     * @return 本周新增文档数
     */
    int selectWeeklyDocumentCount(@Param("weekStartDate") java.util.Date weekStartDate, @Param("document") ArticleDocument document);

}