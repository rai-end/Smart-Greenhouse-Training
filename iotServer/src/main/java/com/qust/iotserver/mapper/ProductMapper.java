package com.qust.iotserver.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.qust.iotserver.pojo.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ProductMapper extends BaseMapper<Product> {

    @Override // 对父类中的查询方法进行重写
    @Select("select * from v_product order by id desc")
    List<Product> selectList(Wrapper<Product> queryWrapper);

    @Select("select * from v_product where uid=#{uid} order by id desc")
    List<Product> mypro(@Param("uid")int uid);

    @Select("select * from v_product where devip like '${devip}%'")
    Product getLikeDevip(@Param("devip")String devip);
}
