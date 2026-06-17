package com.qust.iotserver.controller;

import com.qust.iotserver.mapper.DeviceMapper;
import com.qust.iotserver.mapper.ProductMapper;
import com.qust.iotserver.pojo.Device;
import com.qust.iotserver.pojo.Product;
import com.qust.iotserver.pojo.Record;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/device")
public class DeviceController extends HttpController<DeviceMapper, Device> {
    @Autowired
    DeviceMapper deviceMapper;
    @Autowired
    ProductMapper productMapper;

    @RequestMapping("/device")
    public List<Device> device(int pid){
        return this.pin(deviceMapper.prodev(pid));
    }

    @RequestMapping("/pid")
    public Record pid(String key, Integer uid) {
        final Record record = new Record(); // final初始化完之后，不能再赋值
        if (uid == null && key != null) { // 管理员 key=product
            record.putAll(super.menu(key));
        } else if (uid != null) { // uid != null 租户r
            productMapper.mypro(uid).forEach(item->
                    record.add("product", item.product, item.id));
            return record;
        }
        return record;
    }

    // 张三看张三设备，李四看李四设备 管理员通吃
    @RequestMapping("/mydev")
    public List<Device> mydev(int uid){
        return this.pin(deviceMapper.mydev(uid));
    }

    public List<Device> pin(List<Device> list) {
        // 遍历列表，找到每一个数组元素
        list.forEach(item->item.category=item.category+"("+item.pin+")");
        return list;
    }

    @Override
    public List<Device> select() {
        return this.pin(super.select());
    }
    @Override
    public Object insert(@RequestBody Device bean) {
        bean.createIdcardNum();
        return super.insert(bean);
    }
}
