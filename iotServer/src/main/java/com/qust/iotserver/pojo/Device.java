package com.qust.iotserver.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.qust.iotserver.util.NotNull;
import lombok.Data;

import java.util.Date;
import java.util.UUID;

@Data
@TableName("tbl_device")
public class Device {
    @TableId(type = IdType.AUTO)
    public Integer id;
    @NotNull
    public String device;
    public String idcard; // 不允许为空。但是目前不做限制
    @NotNull
    public Integer cid;
    @NotNull
    public Integer pid;
    public Date ctime =  new Date();

    @TableField(exist = false)
    public String category;
    @TableField(exist = false)
    public Integer pin;
    @TableField(exist = false)
    public String product;
    @TableField(exist = false)
    public Integer uid;

    public void createIdcardNum() {
        this.idcard = this.device + "_" + this.ctime.getTime();
    }
}
