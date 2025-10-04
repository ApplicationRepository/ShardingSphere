package com.api.mapper;

import com.api.entity.UserInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserInfoMapper extends BaseMapper<UserInfo> {


    @Select(value = "CREATE TABLE IF NOT EXISTS #{targetTable} LIKE #{sourceTable}")
    void createTable(String targetTable, String sourceTable);
}
