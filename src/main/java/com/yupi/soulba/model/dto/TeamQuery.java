package com.yupi.soulba.model.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.yupi.soulba.model.request.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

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
     * id
     */
    private List<Long> idList;

    /**
     * 搜索关键词（同时对 队伍名称 和 队伍描述 搜索）
     */
    @TableField(exist = false)
    private String searchKeyText;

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

    /**
     * 状态数组-组合查询不同状态的队伍
     */
    private Integer[] statusArray;
}
