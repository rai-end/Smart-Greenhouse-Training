package com.qust.iotserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.socket.server.standard.ServerEndpointExporter;

@SpringBootApplication
public class IotServerApplication implements WebMvcConfigurer {

    @Bean // websocket开关
    public ServerEndpointExporter exporter() {
        return new ServerEndpointExporter();
    }

    @Override // 对WebMvcConfigurer接口中的方法进行重写
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/file/**").addResourceLocations("file:C:/create/file/");
    }
    public static void main(String[] args) {
        SpringApplication.run(IotServerApplication.class, args);
        System.out.println("Java Project Start Successfully");
    }

}
