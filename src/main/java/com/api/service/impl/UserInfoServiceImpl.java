package com.api.service.impl;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.api.entity.UserInfo;
import com.api.mapper.UserInfoMapper;
import com.api.service.UserInfoService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Log4j2
@Service
public class UserInfoServiceImpl implements UserInfoService {

    @Autowired
    private UserInfoMapper userInfoMapper;

    @Override
    public void addUserInfo() {
        UserInfo userInfo = new UserInfo();
        log.info("userInfo:{}", userInfo);
        this.userInfoMapper.insert(userInfo);
    }

    @Override
    public List<UserInfo> userInfoList() {
        LocalDateTime localDateTime = LocalDateTimeUtil.now();
        LocalDateTime lowerLocalDateTime = localDateTime.minusDays(3);
        LocalDateTime upperLocalDateTime = localDateTime.minusDays(0);
        log.info("lowerLocalDateTime:{},upperLocalDateTime:{}", lowerLocalDateTime, upperLocalDateTime);
        LambdaQueryWrapper<UserInfo> userInfoLambdaQueryWrapper = Wrappers.lambdaQuery(UserInfo.class)
                .ge(UserInfo::getCreateTime, lowerLocalDateTime)
                .le(UserInfo::getCreateTime, upperLocalDateTime);
        return this.userInfoMapper.selectList(userInfoLambdaQueryWrapper);
    }
}
