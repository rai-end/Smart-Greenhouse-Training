package com.qust.iotserver.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data //帮助我们写 set get方法
@TableName("tbl_user") //数据表的表名
public class User { //此处照抄数据库表
    @TableId(type = IdType.AUTO) //id 与 数据库自动绑定
    public Integer id;
    public String username;
    public String password;
    public String status;
    public String user;
    public String state;
    public String mobile;
    public String photo;


}
