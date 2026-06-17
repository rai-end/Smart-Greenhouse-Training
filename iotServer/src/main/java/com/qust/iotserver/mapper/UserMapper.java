package com.qust.iotserver.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.qust.iotserver.pojo.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper // 把这个类创建出一个对象，并且把这个对象放到Spring容器中
public interface UserMapper extends BaseMapper<User> {
    @Select("select * from tbl_user where username=#{username} and password=#{password}")
    User getUser(User user);


    @Override
    @Select("select * from tbl_user where status = '租户' order by id desc")
    List<User> selectList(Wrapper<User> queryWrapper);
}
