package com.qust.iotserver.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.qust.iotserver.util.NotNull;
import lombok.Data;

@Data
@TableName("tbl_city")
public class City {
    @TableId(type = IdType.AUTO) //AUTO_INCREMENT
    public Integer id;
    @NotNull
    public String city;
    @NotNull
    public String address;

}
