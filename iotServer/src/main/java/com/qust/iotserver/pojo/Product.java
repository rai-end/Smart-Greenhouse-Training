package com.qust.iotserver.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.qust.iotserver.util.NotNull;
import lombok.Data;

import java.util.Date;

@Data
@TableName("tbl_product")
public class Product {
    @TableId(type = IdType.AUTO)
    public Integer id;
    @NotNull
    public String product;
    public Integer cid;
    @NotNull
    public Integer uid;
    public String devip;
    public String clientid;
    public Date ctime;
    @TableField(exist = false) // 视图中才有，原表中没有
    public String city;
    @TableField(exist = false) // 视图中才有，原表中没有
    public String user;
}
