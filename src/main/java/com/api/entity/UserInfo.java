package com.api.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName(value = "t_test")
public class UserInfo implements Serializable {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;
    private String testName;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
