package com.yupi.soulba.model.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 队伍和用户信息封装类（脱敏）
 * 
 * @author 过江辉、黄云杰
 */
@Data
public class TeamUserVo implements Serializable {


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
     * 最大人数
     */
    private Integer maxNum;

    /**
     * 过期时间
     */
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
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 队伍创建人用户信息
     */
    UserVo createUserVo;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
