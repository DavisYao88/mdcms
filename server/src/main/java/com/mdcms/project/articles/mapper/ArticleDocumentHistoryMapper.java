package com.mdcms.project.articles.mapper;

import com.mdcms.project.articles.domain.ArticleDocumentHistory;
import java.util.List;

import com.mdcms.project.articles.domain.vo.ArticleDocumentHistoryVo;
import org.apache.ibatis.annotations.Param;

/**
 * 文档历史版本Mapper接口
 *
 * @author Davis Yao
 */
public interface ArticleDocumentHistoryMapper {

    /**
     * 新增历史版本
     *
     * @param history 历史对象
     */
    void insertHistory(ArticleDocumentHistoryVo history);

    /**
     * 删除历史版本
     *
     * @param documentId 文档ID
     * @param historyId  历史ID
     */
    void deleteHistoryById(@Param("documentId") String documentId, @Param("historyId") String historyId);

    /**
     * 删除最老历史版本（删除最早的deleteCount个）
     * @param documentId 文档ID
     * @param deleteCount 删除数量
     * @return 结果
     */
    int deleteOldestHistory(@Param("documentId") String documentId, @Param("deleteCount") int deleteCount);

    /**
     * 更新历史版本
     * @param history 历史对象
     */
    void updateHistory(ArticleDocumentHistory history);

    /**
     * 查询历史记录列表
     */
    List<ArticleDocumentHistoryVo> selectHistoryByDocumentId(String documentId);

}