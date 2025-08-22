package com.mdcms.project.system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.mdcms.common.utils.StringUtils;
import com.mdcms.framework.security.RegisterBody;
import com.mdcms.framework.security.service.SysRegisterService;
import com.mdcms.framework.web.controller.BaseController;
import com.mdcms.framework.web.domain.AjaxResult;
import com.mdcms.project.system.service.ISysConfigService;
import io.swagger.annotations.Api;

/**
 * 注册验证
 * 
 * @author Davis Yao
 */
@Api(tags = "用户注册")
@RestController
@RequestMapping("/register")
public class SysRegisterController extends BaseController
{
    @Autowired
    private SysRegisterService registerService;

    @Autowired
    private ISysConfigService configService;

    @PostMapping
    public AjaxResult register(@RequestBody RegisterBody user)
    {
        if (!("true".equals(configService.selectConfigByKey("sys.account.registerUser"))))
        {
            return error("当前系统没有开启注册功能！");
        }
        String msg = registerService.register(user);
        return StringUtils.isEmpty(msg) ? success() : error(msg);
    }
}
