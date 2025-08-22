package com.mdcms.common.exception.user;

import com.mdcms.common.exception.base.BaseException;

/**
 * 用户信息异常类
 * 
 * @author Davis Yao
 */
public class UserException extends BaseException
{
    private static final long serialVersionUID = 1L;

    public UserException(String code, Object[] args)
    {
        super("user", code, args, null);
    }
}
