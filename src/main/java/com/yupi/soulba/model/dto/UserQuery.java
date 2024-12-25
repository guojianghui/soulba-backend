package com.yupi.soulba.model.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.yupi.soulba.model.request.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.List;

/**
 * 查询用户列表封装类
 */
@Data
public class UserQuery {

    @TableField(exist = false)
    private static final long serialVersionUID = -7824555012173996763L;
    
    /**
     * 根据标签搜索
     */
    private List<String> tagNameList;

    /**
     * 搜索关键词（同时对 昵称 和 个性签名 搜索）
     */
    @TableField(exist = false)
    private String searchText;
}
