package com.qust.iotserver.controller;

import com.qust.iotserver.mapper.CityMapper;
import com.qust.iotserver.pojo.City;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin
@RestController
@RequestMapping("/city")
public class CityController extends HttpController<CityMapper, City> {

}
