package com.yupi.soulba.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yupi.soulba.model.domain.UserTeam;
import com.yupi.soulba.service.UserTeamService;
import com.yupi.soulba.mapper.UserTeamMapper;
import org.springframework.stereotype.Service;

/**
* @author 过江辉
* @description 针对表【user_team(用户队伍关系表)】的数据库操作Service实现
* @createDate 2024-12-15 11:19:59
*/
@Service
public class UserTeamServiceImpl extends ServiceImpl<UserTeamMapper, UserTeam>
    implements UserTeamService{

}




