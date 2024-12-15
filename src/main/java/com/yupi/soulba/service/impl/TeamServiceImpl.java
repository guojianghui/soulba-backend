package com.yupi.soulba.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yupi.soulba.model.domain.Team;
import com.yupi.soulba.service.TeamService;
import com.yupi.soulba.mapper.TeamMapper;
import org.springframework.stereotype.Service;

/**
* @author 过江辉
* @description 针对表【team(队伍)】的数据库操作Service实现
* @createDate 2024-12-15 11:18:32
*/
@Service
public class TeamServiceImpl extends ServiceImpl<TeamMapper, Team>
    implements TeamService{

}




