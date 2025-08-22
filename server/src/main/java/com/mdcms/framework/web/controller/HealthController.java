package com.mdcms.framework.web.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.mdcms.framework.web.domain.AjaxResult;

/**
 * 健康检查控制器
 * 
 * @author Davis Yao
 */
@RestController
public class HealthController extends BaseController
{
    /**
     * 健康检查接口
     */
    @GetMapping("/health")
    public AjaxResult health()
    {
        return success("服务运行正常");
    }
}