package com.yupi.soulba.model.dto;

import com.yupi.soulba.common.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 查询队伍列表封装类
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class TeamQuery extends PageRequest {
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
     * 用户ID
     */
    private Long userId;

    /**
     * 状态 0 - 公开, 1 - 私有, 2 - 加密
     */
    private Integer status;
}
