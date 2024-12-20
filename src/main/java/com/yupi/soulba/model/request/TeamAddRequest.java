package com.yupi.soulba.model.request;


import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 队伍添加请求体
 *
 * @author 黄云杰、过江辉
 */
@Data
public class TeamAddRequest implements Serializable {

    @TableField(exist = false)
    private static final long serialVersionUID = 3191241716373120793L;

    /**
     * 队伍名称
     */
    private String name;

    /**
     * 描述
     */
    private String description;

    /**
     * 最大人数
     */
    private Integer maxNum;

    /**
     * 过期时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date expireTime;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 状态 0 - 公开, 1 - 私有, 2 - 加密
     */
    private Integer status;

    /**
     * 队伍密码
     */
    private String password;
}
