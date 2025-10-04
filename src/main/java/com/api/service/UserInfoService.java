package com.api.service;

import com.api.entity.UserInfo;

import java.util.List;

public interface UserInfoService {
    void addUserInfo();

    List<UserInfo> userInfoList();
}
