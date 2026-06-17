package com.qust.iotserver.controller;

import com.qust.iotserver.pojo.Record;
import com.qust.iotserver.util.HttpConn;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/weather")
public class WeatherController {

    @RequestMapping("/today")
    public Record today(@RequestParam(required = false) String cityCode){
        Record record = new Record();
        try { // 获取网页源代码，说白了就是一个爬虫
            // 如果没有传cityCode，默认使用54857
            String countyId = cityCode != null ? cityCode : "54857";
            HttpConn.mMapHeader = new HashMap<>();
            HttpConn.mMapHeader.put("Cookie", "lc2=53798; lc=53798; wc=53798; wc_n=%25u4FE1%25u90FD%25u533A;" +
                    " __ad_cookie_mapping_tck_630=e549ec7a7c29e6396f6902a83de4a73b; positionCityID=60820;" +
                    " positionCityPinyin=laoshan; Hm_lvt_a3f2879f6b3620a363bec646b7a8bcdd=1762649885,1762667050,1765068305,1765077216;" +
                    " HMACCOUNT=007CB2680F9187E8; lastProvinceId=31; lastCityId=54857; " +
                    "lastCountyId=" + countyId + ";" +
                    " lastTownId=-1; lastTownTime=1765077241; Hm_lpvt_a3f2879f6b3620a363bec646b7a8bcdd=1765077261;" +
                    " lastCountyTime=1765077261; lastCountyPinyin=;");
            String html = HttpConn.get("https://tianqi.2345.com/");
            Document dom = Jsoup.parse(html); // 解析网页源代码
            List<Integer> lowList = new ArrayList<>();
            List<Integer> highList = new ArrayList<>();
            List<String> timeList = new ArrayList<>();
            List<String> statusList = new ArrayList<>();

            for (Element element : dom.getElementsByClass("banner-right-con-list-temp")) {
                String temperature = element.text().replace("°","");
                lowList.add(Integer.parseInt(temperature.split("~")[0]));
                highList.add(Integer.parseInt(temperature.split("~")[1]));
            }
            for (Element element : dom.getElementsByClass("banner-right-con-list-time")) {
                timeList.add(element.text());
            }
            for (Element element : dom.getElementsByClass("banner-right-con-list-status")) {
                statusList.add(element.text());
            }
            record.put("lowList", lowList);
            record.put("highList", highList);
            record.put("timeList", timeList);
            record.put("statusList", statusList);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("断网了");
        }

        return record;
    }



}
