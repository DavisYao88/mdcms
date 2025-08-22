package com.mdcms.project.articles.service.impl;

import com.mdcms.framework.aspectj.lang.annotation.DataScope;
import com.mdcms.project.articles.domain.ArticleDocument;
import com.mdcms.project.articles.domain.vo.ArticleDocumentHistoryVo;
import com.mdcms.project.articles.domain.vo.ArticleDocumentVo;
import com.mdcms.project.articles.mapper.ArticleDocumentHistoryMapper;
import com.mdcms.project.articles.mapper.ArticleDocumentMapper;
import com.mdcms.project.articles.service.ArticleDocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.stream.Collectors;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static com.mdcms.common.utils.SecurityUtils.getUserId;

/**
 * 文章文档服务实现
 *
 * @author Davis Yao
 */
@Service
public class ArticleDocumentServiceImpl implements ArticleDocumentService {

    @Autowired
    private ArticleDocumentMapper articleDocumentMapper;

    @Autowired
    private ArticleDocumentHistoryMapper articleDocumentHistoryMapper;

    
    @Value("${articles.history-max}")
        private int historyMax = 10;

    /**
     * 批量更新文档
     */
    @Override
    @Transactional
    public int updateDocumentBatch(List<ArticleDocumentVo> documentList) {
        return documentList.stream()
                .mapToInt(this::processDocument)
                .sum();
    }

    /**
     * 处理单个文档
     * @param vo 文档VO对象
     * @return 处理结果
     */
    private int processDocument(ArticleDocumentVo vo) {
        // 检查文档是否存在且未被逻辑删除
        Optional<ArticleDocument> existingDoc = Optional.ofNullable(articleDocumentMapper.selectDocumentById(vo.getId()))
                .filter(doc -> !"1".equals(doc.getStatus()));

        ArticleDocumentVo document = createOrUpdateDocument(vo);

        if (existingDoc.isPresent()) {
            // 如果文档存在，则更新文档
            int result = articleDocumentMapper.updateDocument(document);
            updateDocumentHistory(vo.getHistory());
            return result;
        } else {
            // 如果文档不存在，则新增文档
            document.setCreateBy(getUserId().toString());
            document.setCreateTime(new Date());
            int result = articleDocumentMapper.insertDocument(document);

            // 插入新的历史记录
            insertNewHistoryRecords(vo);
            return result;
        }
    }

    /**
     * 创建或更新文档对象
     * @param vo 文档VO对象
     * @return 文档VO对象
     */
    private ArticleDocumentVo createOrUpdateDocument(ArticleDocumentVo vo) {
        ArticleDocumentVo document = new ArticleDocumentVo();
        document.setId(vo.getId());
        document.setTitle(vo.getTitle());
        document.setParentId(vo.getParentId());
        document.setSort(vo.getSort());
        document.setUpdateBy(getUserId().toString());
        document.setUpdateTime(new Date());
        return document;
    }

    /**
     * 插入新的历史记录
     * @param vo 文档VO对象
     */
    private void insertNewHistoryRecords(ArticleDocumentVo vo) {
        String userId = getUserId().toString();
        Date now = new Date();
        
        vo.getHistory().forEach(history -> {
            history.setDocumentId(vo.getId());
            history.setParentId(vo.getParentId());
            history.setParentTitle(vo.getParentTitle());
            history.setHistoryId(UUID.randomUUID().toString());
            history.setTitle(vo.getTitle());
            history.setSort(vo.getSort());
            history.setCreateBy(userId);
            history.setCreateTime(now);
            articleDocumentHistoryMapper.insertHistory(history);
        });
    }

    /**
     * 查询文档详情
     */
    @Override
    public ArticleDocumentVo selectDocumentById(String id) {
        return Optional.ofNullable(articleDocumentMapper.selectDocumentById(id))
                .map(this::buildDocumentVo)
                .orElse(null);
    }

    /**
     * 构建文档VO对象
     * @param doc 文档对象
     * @return 文档VO对象
     */
    private ArticleDocumentVo buildDocumentVo(ArticleDocument doc) {
        ArticleDocumentVo vo = new ArticleDocumentVo();
        vo.setId(doc.getId());
        vo.setStatus(doc.getStatus());
        vo.setCreateTime(doc.getCreateTime());
        vo.setUpdateTime(doc.getUpdateTime());

        // 从历史记录中获取最新内容、标题和父级ID
        List<ArticleDocumentHistoryVo> historyList = articleDocumentHistoryMapper.selectHistoryByDocumentId(doc.getId());
        Optional<ArticleDocumentHistoryVo> latestHistory = historyList.stream().findFirst();
        
        latestHistory.ifPresent(history -> {
            vo.setTitle(history.getTitle());
            vo.setContent(history.getContent());
            vo.setParentId(history.getParentId());
            vo.setSort(history.getSort());
        });
        
        // 如果没有历史记录，则使用文档标题
        if (!latestHistory.isPresent()) {
            vo.setTitle(doc.getTitle());
        }

        return vo;
    }

    /**
     * 查询文档列表
     */
    @Override
    @DataScope(userAlias = "u")
    public List<ArticleDocument> selectDocumentList(ArticleDocumentVo document) {
        return articleDocumentMapper.selectDocumentList(document);
    }

    /**
     * 查看文档列表包含历史
     * @param document 文档对象
     * @return
     */
    @Override
    public List<ArticleDocumentVo> selectDocumentListAndHistory(ArticleDocumentVo document) {
        return articleDocumentMapper.selectDocumentList(document)
                .stream()
                .filter(doc -> !"1".equals(doc.getStatus()))
                .map(this::convertToVo)
                .collect(Collectors.toList());
    }

    /**
     * 将文档对象转换为VO对象
     * @param doc 文档对象
     * @return 文档VO对象
     */
    private ArticleDocumentVo convertToVo(ArticleDocument doc) {
        ArticleDocumentVo vo = new ArticleDocumentVo();
        vo.setId(doc.getId());
        vo.setTitle(doc.getTitle());
        vo.setParentId(doc.getParentId());
        vo.setParentTitle(doc.getParentTitle());
        vo.setSort(doc.getSort());
        vo.setStatus(doc.getStatus());
        vo.setCreateBy(doc.getCreateBy());
        vo.setCreateByName(doc.getCreateByName());
        vo.setCreateTime(doc.getCreateTime());
        vo.setUpdateBy(getUserId().toString());
        vo.setUpdateByName(doc.getUpdateByName());
        vo.setUpdateTime(new Date());

        List<ArticleDocumentHistoryVo> historyList = articleDocumentHistoryMapper.selectHistoryByDocumentId(doc.getId());
        vo.setHistory(historyList);
        
        // 从历史记录中获取最新内容
        historyList.stream().findFirst()
                .ifPresent(history -> vo.setContent(history.getContent()));

        return vo;
    }

    public void updateDocumentHistory(List<ArticleDocumentHistoryVo> historyList) {
        if (historyList == null || historyList.isEmpty()) {
            return;
        }
        
        String documentId = historyList.get(0).getDocumentId();
        // 获取数据库中已存在的历史记录数量
        List<ArticleDocumentHistoryVo> existingHistories = articleDocumentHistoryMapper.selectHistoryByDocumentId(documentId);
        int existingHistoryCount = existingHistories.size();

        // 对历史记录列表进行排序：首先按sort升序，sort相同时按createTime升序
        historyList.sort(Comparator
                .comparing(ArticleDocumentHistoryVo::getSort)
                .thenComparing(ArticleDocumentHistoryVo::getCreateTime));

        // 插入新的历史记录
        String userId = getUserId().toString();
        Date now = new Date();
        
        historyList.forEach(history -> {
            history.setDocumentId(history.getDocumentId());
            history.setHistoryId(UUID.randomUUID().toString());
            history.setTitle(history.getTitle());
            history.setCreateBy(userId);
            history.setCreateTime(now);
            articleDocumentHistoryMapper.insertHistory(history);
        });

        // 计算需要删除的历史记录数量
        int newHistoryCount = historyList.size();
        int totalHistoryCount = existingHistoryCount + newHistoryCount;
        int toDeleteCount = totalHistoryCount - historyMax;

        // 如果需要删除历史记录，则删除最早的记录
        if (toDeleteCount > 0) {
            articleDocumentHistoryMapper.deleteOldestHistory(documentId, toDeleteCount);
        }
    }
    
    /**
     * 查询文档历史
     * @param documentId
     * @return
     */
    @Override
    public List<ArticleDocumentHistoryVo> selectDocumentHistory(String documentId) {
        return articleDocumentHistoryMapper.selectHistoryByDocumentId(documentId);
    }

    /**
     * 查询本周新增文档数
     * @param weekStartDate 本周开始时间
     * @param document 文档对象，用于传递数据权限参数
     * @return 本周新增文档数
     */
    @Override
    @DataScope(userAlias = "u")
    public int selectWeeklyDocumentCount(Date weekStartDate, ArticleDocument document) {
        if (document == null) {
            document = new ArticleDocument();
            document.setParams(new HashMap<>());
        }
        return articleDocumentMapper.selectWeeklyDocumentCount(weekStartDate, document);
    }

}