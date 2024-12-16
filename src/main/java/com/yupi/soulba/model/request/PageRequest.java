package com.yupi.soulba.model.request;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import java.io.Serializable;

/**
 * 通用分页请求参数
 * 
 * @author 过江辉 黄云杰
 */
@Data
public class PageRequest implements Serializable {

    @TableField(exist = false)
    private static final long serialVersionUID = -2441281134552197651L;
    
    /**
     * 页面大小
     */
    protected int pageSize = 10;

    /**
     * 当前是第几页
     */
    protected int pageNum = 1;
}
