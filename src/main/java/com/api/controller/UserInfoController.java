package com.api.controller;

import com.api.entity.ResponseResult;
import com.api.entity.UserInfo;
import com.api.service.UserInfoService;
import com.api.util.ResponseResultUtil;
import org.apache.tomcat.util.http.ResponseUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserInfoController {

    @Autowired
    private UserInfoService userInfoService;


    @GetMapping(value = "/add")
    public ResponseResult<?> add() {
        this.userInfoService.addUserInfo();
        return ResponseResultUtil.ok();
    }


    @GetMapping(value = "/list")
    public ResponseResult<?> list() {
        List<UserInfo> userInfoList= this.userInfoService.userInfoList();
        return ResponseResultUtil.ok(userInfoList);
    }

}
