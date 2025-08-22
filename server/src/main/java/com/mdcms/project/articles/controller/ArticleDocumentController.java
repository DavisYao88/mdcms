package com.mdcms.project.articles.controller;

import com.mdcms.framework.aspectj.lang.annotation.Log;
import com.mdcms.framework.aspectj.lang.enums.BusinessType;
import com.mdcms.framework.web.page.TableSupport;
import com.mdcms.project.articles.domain.ArticleDocument;
import com.mdcms.project.articles.domain.ArticleDocumentHistory;
import com.mdcms.project.articles.domain.vo.ArticleDocumentVo;
import com.mdcms.project.articles.service.ArticleDocumentService;
import com.mdcms.framework.web.domain.AjaxResult;
import com.mdcms.framework.web.controller.BaseController;
import com.mdcms.framework.web.page.PageDomain;
import com.mdcms.framework.web.page.TableDataInfo;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Calendar;
import java.util.HashMap;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.validation.annotation.Validated;

/**
 * 文章文档控制器
 *
 * @author Davis Yao
 */
@Api(tags = "文章文档管理")
@RestController
@RequestMapping("/articles/document")
public class ArticleDocumentController extends BaseController {

    @Autowired
    private ArticleDocumentService documentService;
    @Autowired
    private ArticleDocumentService articleDocumentService;


    /**
     * 获取文档列表
     * @param document 文档对象
     * @return 文档列表
     */
    @GetMapping("/list")
    public TableDataInfo list(ArticleDocumentVo document) {
        startPage();
        List<ArticleDocument> list = documentService.selectDocumentList(document);
        return getDataTable(list);
    }

    @GetMapping("/listAndHistory")
    public TableDataInfo listAndHistory(ArticleDocumentVo document) {
        startPage();
        document.setCreateBy(getUserId().toString());
        List<ArticleDocumentVo> list = documentService.selectDocumentListAndHistory(document);
        return getDataTable(list);
    }

    /**
     * 获取文档详情
     * @param id 文档ID
     * @return 文档对象
     */
    @GetMapping("/{id}/info")
    public AjaxResult getDocument(@PathVariable String id) {
        return AjaxResult.success(documentService.selectDocumentById(id));
    }

    /**
     * 批量更新文档
     */
    @Log(title = "批量更新文档", businessType = BusinessType.UPDATE)
    @PostMapping("/batch")
    public AjaxResult updateBatch(@RequestBody List<ArticleDocumentVo> documentList)
    {
        return toAjax(documentService.updateDocumentBatch(documentList));
    }

    /**
     * 获取文档历史版本
     * @param documentId 文档ID
     * @return 历史版本列表
     */
    @GetMapping("/history/{documentId}")
    public AjaxResult getHistory(@PathVariable String documentId) {
        return AjaxResult.success(articleDocumentService.selectDocumentHistory(documentId));
    }

    /**
     * 获取本周新增文章数
     * @return 本周新增文章数
     */
    @GetMapping("/weeklyCount")
    public AjaxResult getWeeklyArticleCount() {
        // 计算本周开始时间
        Calendar calendar = Calendar.getInstance();
        calendar.setFirstDayOfWeek(Calendar.MONDAY);
        calendar.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        
        // 创建文档对象以传递数据权限参数
        ArticleDocument document = new ArticleDocument();
        document.setParams(new HashMap<>());
        
        // 调用服务获取本周新增文章数
        int count = documentService.selectWeeklyDocumentCount(calendar.getTime(), document);
        return AjaxResult.success(count);
    }
}