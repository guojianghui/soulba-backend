package com.yupi.soulba.model.request;


import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 队伍更新请求体
 *
 * @author 黄云杰、过江辉
 */
@Data
public class TeamUpdateRequest implements Serializable {

    @TableField(exist = false)
    private static final long serialVersionUID = -3150607592107505943L;

    /**
     * id
     */
    private Long id;
    
    /**
     * 队伍名称
     */
    private String name;

    /**
     * 描述
     */
    private String description;

    /**
     * 过期时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date expireTime;

    /**
     * 状态 0 - 公开, 1 - 私有, 2 - 加密
     */
    private Integer status;

    /**
     * 队伍密码
     */
    private String password;
}
