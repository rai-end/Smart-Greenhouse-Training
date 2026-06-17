package com.qust.iotserver.controller;

import com.qust.iotserver.mapper.IndustryMapper;
import com.qust.iotserver.pojo.Industry;
import com.qust.iotserver.pojo.Record;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin
@RestController
@RequestMapping("/industry")
public class IndustryController extends HttpController<IndustryMapper, Industry>{

    @RequestMapping("/option")
    public Record option() {
        Record record = new Record();
        record.opt("industry", "智慧大棚行业", "房地产行业", "青岛外贸行业");
        return record;
    }
}
