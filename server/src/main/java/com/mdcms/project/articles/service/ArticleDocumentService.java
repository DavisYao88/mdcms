package com.mdcms.project.articles.service;

import com.mdcms.project.articles.domain.ArticleDocument;
import com.mdcms.project.articles.domain.ArticleDocumentHistory;
import com.mdcms.project.articles.domain.vo.ArticleDocumentHistoryVo;
import com.mdcms.project.articles.domain.vo.ArticleDocumentVo;

import java.util.List;

/**
 * 文章文档Service接口
 *
 * @author Davis Yao
 */
public interface ArticleDocumentService {
    /**
     * 批量更新文档
     * @param documentList 文档列表
     * @return 结果
     */
    int updateDocumentBatch(List<ArticleDocumentVo> documentList);

    /**
     * 查询文档详情）
     *
     * @param id 文档ID
     * @return 文档对象
     */
    ArticleDocumentVo selectDocumentById(String documentId);

    /**
     * 查询文档列表
     * @param document 文档对象
     * @return 文档列表
     */
    List<ArticleDocument> selectDocumentList(ArticleDocumentVo document);


    /**
     * 查询文档列表（包含历史版本）
     * @param document 文档对象
     * @return 文档列表
     */
    List<ArticleDocumentVo> selectDocumentListAndHistory(ArticleDocumentVo document);

    /**
     * 查询文档历史列表
     * @param document
     * @return
     */
    List<ArticleDocumentHistoryVo> selectDocumentHistory(String documentId);

    /**
     * 查询本周新增文档数
     * @param weekStartDate 本周开始时间
     * @param document 文档对象，用于传递数据权限参数
     * @return 本周新增文档数
     */
    int selectWeeklyDocumentCount(java.util.Date weekStartDate, ArticleDocument document);
}