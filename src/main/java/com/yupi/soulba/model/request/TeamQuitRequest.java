package com.yupi.soulba.model.request;


import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import java.io.Serializable;

/**
 * 退出队伍请求体
 *
 * @author 黄云杰、过江辉
 */
@Data
public class TeamQuitRequest implements Serializable {

    @TableField(exist = false)
    private static final long serialVersionUID = 7336845530985466524L;

    /**
     * 队伍Id
     */
    private Long teamId;
    
}
