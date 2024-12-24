package com.yupi.soulba.service;

import com.yupi.soulba.model.domain.Team;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yupi.soulba.model.domain.User;
import com.yupi.soulba.model.dto.TeamQuery;
import com.yupi.soulba.model.request.TeamDisbandRequest;
import com.yupi.soulba.model.request.TeamJoinRequest;
import com.yupi.soulba.model.request.TeamQuitRequest;
import com.yupi.soulba.model.request.TeamUpdateRequest;
import com.yupi.soulba.model.vo.TeamUserVo;

import java.util.List;

/**
* @author 过江辉
* @description 针对表【team(队伍)】的数据库操作Service
* @createDate 2024-12-15 11:18:32
*/
public interface TeamService extends IService<Team> {

    /**
     * 创建队伍
     * @param team
     * @param loginUser
     * @return
     */
    long addTeam(Team team, User loginUser);
    
    /**
     * 解散队伍
     * @param teamDisbandRequest
     * @param loginUser
     * @return
     */
    boolean disbandTeam(TeamDisbandRequest teamDisbandRequest, User loginUser);

    /**
     * 搜索队伍（公开 or 加密）
     * @param teamQuery
     * @param isAdmin
     * @return
     */
    List<TeamUserVo> listTeams(TeamQuery teamQuery, boolean isAdmin);

    /**
     * 搜索队伍（公开 and 加密）
     * @param searchKeyText
     * @return
     */
    List<TeamUserVo> listTeamsSearchTeam(String searchKeyText, boolean isAdmin);

    /**
     * 更新队伍
     * @param teamUpdateRequest
     * @param loginUser
     * @return
     */
    boolean updateTeam(TeamUpdateRequest teamUpdateRequest, User loginUser);

    /**
     * 加入队伍
     * @param teamJoinRequest
     * @param loginUser
     * @return
     */
    boolean joinTeam(TeamJoinRequest teamJoinRequest, User loginUser);

    /**
     * 退出队伍
     * @param teamQuitRequest
     * @param loginUser
     * @return
     */
    boolean quitTeam(TeamQuitRequest teamQuitRequest, User loginUser);
}
