package com.yupi.soulba.model.request;


import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import java.io.Serializable;

/**
 * 加入队伍请求体
 *
 * @author 黄云杰、过江辉
 */
@Data
public class TeamJoinRequest implements Serializable {

    @TableField(exist = false)
    private static final long serialVersionUID = -2526391882474519492L;
    
    /**
     * 队伍Id
     */
    private Long teamId;

    /**
     * 队伍密码
     */
    private String password;
}
