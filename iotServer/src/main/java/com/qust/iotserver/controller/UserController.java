package com.qust.iotserver.controller;

import com.qust.iotserver.mapper.UserMapper;
import com.qust.iotserver.pojo.Record;
import com.qust.iotserver.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@CrossOrigin // 允许前端请求
@RestController // 把它变成Controller控制器，存放入容器中
@RequestMapping("/user") // 配置地址
public class UserController extends HttpController<UserMapper,User>{
    @Autowired // 从容器中取出
    UserMapper userMapper;


    @RequestMapping("/option")
    public Record option(){
        Record record = new Record();
        record.opt("status","租户","管理员");
        record.opt("state","未审核","审核通过");
        return  record;
    }

    @RequestMapping("/login")
    public Map<String, Object> login(User user){
        Map<String, Object> map = new HashMap<>();
        User result = userMapper.getUser(user);
        if (result != null) { //查询到了此人
            map.put("code", 1);
            map.put("uid",result.id);
            map.put("status", result.status);
        } else {
            map.put("code", 0);
        }
        return map;
    }


}
