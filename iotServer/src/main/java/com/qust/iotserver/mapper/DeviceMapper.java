package com.qust.iotserver.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.qust.iotserver.pojo.Device;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DeviceMapper extends BaseMapper<Device> {

    @Override
    @Select("select * from v_device order by id desc")
    List<Device> selectList(Wrapper<Device> queryWrapper);

    @Select("select * from v_device where uid=#{uid} order by id desc")
    List<Device> mydev(@Param("uid")int uid);
    // 当形参是基本数据类型时，或是字符串时，且类又是interface接口，
    // Java编译器在编译时，会对接口方法的形参进行改名，这不是我们想要的过程

    @Select("select * from v_device where pid=#{pid} order by id desc")
    List<Device> prodev(@Param("pid")int pid);







}
