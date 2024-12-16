package com.yupi.soulba.model.request;


import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.io.Serializable;

/**
 * 用户登录请求体
 *
 * @author 黄云杰、过江辉
 */
@Data
public class UserLoginRequest implements Serializable {

    @TableField(exist = false)
    private static final long serialVersionUID = 7244941898893888540L;
    
    /**
     * 用户账号
     */
    private String userAccount;

    /**
     * 用户密码
     */
    private String userPassword;

}
