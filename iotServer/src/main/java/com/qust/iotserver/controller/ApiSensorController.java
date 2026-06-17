package com.qust.iotserver.controller;

import com.google.gson.Gson;
import com.qust.iotserver.mapper.DatadictMapper;
import com.qust.iotserver.mapper.ProductMapper;
import com.qust.iotserver.pojo.Datadict;
import com.qust.iotserver.pojo.Record;
import com.qust.iotserver.pojo.Sensor;
import com.qust.iotserver.util.EventBus;
import com.qust.iotserver.util.HttpConn;
import com.qust.iotserver.util.WSUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin
@RestController
@RequestMapping("/api")
public class ApiSensorController {
    @Autowired
    DatadictMapper datadictMapper;
    @Autowired
    ProductMapper productMapper;

    @RequestMapping("/sensor")
    public void sensor(String data){
        Sensor sensor = Sensor.parse(data);
        String devip = sensor.devip.substring(0, sensor.devip.length() - 5);
        String json = new Gson().toJson(sensor);
        System.out.println(sensor); //
        String mykey = null;
        try {
            mykey = productMapper.getLikeDevip(devip).product;
        } catch (Exception e) { // 应该不会走报错
            mykey = devip;
            throw new RuntimeException(e);
        }
        String value = datadictMapper.getValue(mykey);
        if (value != null) { //如果原有的value存在，我们做更新
            datadictMapper.setValue(new Datadict(mykey, json));
        } else { // 与原来就没有这个mykey，没有对应的value，我们做新增。
            datadictMapper.insert(new Datadict(mykey, json));
        } // python ---> java ---> websocket
        EventBus.getDefault().postUpdate(json);
    }

    @RequestMapping("javaip")
    public Record javaip(String devip){
        System.out.println(devip + "/api/javaip?javaip=" + WSUtil.localHttpIP());
        Record record = Record.ok();
        try {

            HttpConn.get(devip + "/api/javaip?javaip=" + WSUtil.localHttpIP());
        } catch (Exception e) { // code 0
            record.failMsg("无法连接物联网设备。。。1.断网 2.设备无电源 3.设备IP错误");
            throw new RuntimeException(e);
        }
        return record;
    }




}
