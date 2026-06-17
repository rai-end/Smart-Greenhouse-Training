package com.qust.iotserver.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.qust.iotserver.util.NotNull;
import lombok.Data;

import java.util.Date;

@Data
@TableName("tbl_industry")
public class Industry {
    @TableId(type = IdType.AUTO) //AUTO_INCREMENT
    public Integer id;
    @NotNull
    public String industry;
    @NotNull
    public String title;
    @NotNull
    public String content;
    public String logo; // 在数据库中存储的是图片地址
    public Date ctime; // java.util.Date


}

