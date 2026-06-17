package com.qust.iotserver.controller;

import com.qust.iotserver.mapper.ProductMapper;
import com.qust.iotserver.pojo.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/product")
public class ProductController extends HttpController<ProductMapper, Product>{
    @Autowired
    ProductMapper productMapper;

    @RequestMapping("/pro")
    public List<Product> pro(int uid){
        return productMapper.mypro(uid);
    }

}
