package com.yupi.soulba.model.request;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.io.Serializable;

/**
 * 用户注册请求体
 *
 * @author 黄云杰、过江辉
 */
@Data
public class UserRegisterRequest implements Serializable {

    @TableField(exist = false)
    private static final long serialVersionUID = 8062466822478082320L;
    
    /**
     * 用户账号
     */
    private String userAccount;

    /**
     * 用户密码
     */
    private String userPassword;

    /**
     * 校验密码
     */
    private String checkPassword;

    /**
     * 星球编号
     */
    private String planetCode;
}
