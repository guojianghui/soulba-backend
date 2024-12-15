package com.yupi.soulba.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yupi.soulba.common.ErrorCode;
import com.yupi.soulba.exception.BusinessException;
import com.yupi.soulba.model.domain.Team;
import com.yupi.soulba.model.domain.User;
import com.yupi.soulba.model.domain.UserTeam;
import com.yupi.soulba.model.enums.TeamStatusEnum;
import com.yupi.soulba.service.TeamService;
import com.yupi.soulba.mapper.TeamMapper;
import com.yupi.soulba.service.UserTeamService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.Optional;

/**
* @author 过江辉
* @description 针对表【team(队伍)】的数据库操作Service实现
* @createDate 2024-12-15 11:18:32
*/
@Service
public class TeamServiceImpl extends ServiceImpl<TeamMapper, Team> implements TeamService{

    @Resource
    private UserTeamService userTeamService;
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public long addTeam(Team team, User loginUser) {
        // 1. 请求参数是否为空
        if(team == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        // 2. 当前用户是否登录 未登录不允许创建队伍
        if(loginUser == null) {
            throw new BusinessException(ErrorCode.NOT_LOGIN);
        }
        final long userId = loginUser.getId();
        // 3. 校验信息
        //    1. 队伍人数 > 1 且 <= 20
        int maxNum = Optional.ofNullable(team.getMaxNum()).orElse(0);
        if (maxNum < 1 || maxNum > 20) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "队伍人数不满足创建要求");
        }
        //    2. 队伍名长度 <= 20
        String name = team.getName();
        if(StringUtils.isBlank(name) || name.length() > 20){
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "队伍名不满足创建要求");
        }
        //    3. 队伍描述 <= 512
        String description = team.getDescription();
        if (StringUtils.isNotBlank(description) && description.length() > 512) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "队伍描述过长,不满足创建要求");
        }
        //    4. status是否合法 不传默认为公开(0)
        int status = Optional.ofNullable(team.getStatus()).orElse(0);
        TeamStatusEnum statusEnum = TeamStatusEnum.getEnumByValue(status);
        if(statusEnum == null){
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "队伍状态不满足创建要求");
        }
        //    5. 如果队伍是加密状态 一定要有密码
        String passWord = team.getPassword();
        if(TeamStatusEnum.SECRET.equals(statusEnum) 
                && (StringUtils.isBlank(passWord) || passWord.length() > 32)) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "加密队伍密码设置有误");
        }
        //    6. 过期时间 > 当前时间
        Date expireTime = team.getExpireTime();
        if(new Date().after(expireTime)) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "过期时间早于当前时间");
        }
        //    7. 用户最多创建五个队伍
        //    todo 有bug 如果同时创建100个队伍？
        QueryWrapper<Team> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("userId", userId);
        long hasTeamNum = this.count(queryWrapper);
        if(hasTeamNum >= 5) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "创建队伍数量超过上限");
        }
        // 4. 插入 队伍信息 => 队伍表
        team.setId(null);
        team.setUserId(userId);
        boolean result = this.save(team);
        Long teamId = team.getId();
        if(!result || teamId == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "创建队伍失败");
        }
        // 5. 插入 用户-队伍关系信息 => 用户队伍关系表
        UserTeam userTeam = new UserTeam();
        userTeam.setId(null);
        userTeam.setUserId(userId);
        userTeam.setTeamId(teamId);
        userTeam.setJoinTime(new Date());
        result = userTeamService.save(userTeam);
        Long userTeamId = userTeam.getId();
        if(!result || userTeamId == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "创建队伍失败");
        }
        return teamId;
    }
}




