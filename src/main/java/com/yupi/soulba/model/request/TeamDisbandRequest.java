package com.yupi.soulba.model.request;


import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import java.io.Serializable;

/**
 * 解散队伍请求体
 *
 * @author 黄云杰、过江辉
 */
@Data
public class TeamDisbandRequest implements Serializable {

    @TableField(exist = false)
    private static final long serialVersionUID = 6568735266600768156L;

    /**
     * 队伍Id
     */
    private Long teamId;
}
