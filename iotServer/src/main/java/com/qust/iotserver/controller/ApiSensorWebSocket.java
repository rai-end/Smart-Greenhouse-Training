package com.qust.iotserver.controller;

import com.qust.iotserver.util.EventBus;
import com.qust.iotserver.util.Observer;
import com.qust.iotserver.util.WSUtil;
import org.springframework.stereotype.Component;

import javax.websocket.OnClose;
import javax.websocket.OnMessage;
import javax.websocket.OnOpen;
import javax.websocket.Session;
import javax.websocket.server.ServerEndpoint;
import java.util.ArrayList;
import java.util.List;

/**
 * http协议和websocket通信协议 有什么区别？
 * http协议：1. 是单向的，A--->B，不能B--->A，主动方一定是A，A是可以接受B的回信
 *          2. 响应完之后，就会断开连接（断连），内存占用小
 *          3. 代码简单，比较消耗流量
 * websocket协议：1. 是双向的，不区分主动方
 *               2. 有一方必须是网页
 *               3. 双方一直在线，不断连，一直占据内存
 * mqtt协议：1. 双向的，能在服务器和硬件之间双向连接，不断连，有一方必须是硬件
 *          2. 占用带宽很小，能够在若网络环境中，平稳的传输数据，但是代码量大
 *          3. 企业中，看重有优点。占用带宽极小，省流量
 * */

// 类与类之间的通信
@Component // 虽然不是控制器，但它也是Spring的一个组件，依然要放到Spring容器中
@ServerEndpoint("/websocket") // websocket通信协议
public class ApiSensorWebSocket implements Observer {
    // 1.注解换了 2.配地址 3.打开websocket开关 4.不重要代码
    List<Session> sessionList = new ArrayList<Session>();

    // 项目启动时就会先做这件事
    public ApiSensorWebSocket() { // 把观察者放入到EventBus队列中
        EventBus.getDefault().register(this);
    }

    @Override
    public void update(String msg) { // 接受EventBus发来的消息
        //       Http协议    观察者    websocket协议
        // python ---> java ---> websocket ---> 网页
        // 连接上这个类的网页可能不止一个，需要用for来发消息给这些网页
        for (Session session : sessionList) {
            WSUtil.sendClient(session, msg);
        }

    }

    @Override
    public void destroy() { // 这个对象消亡时，把这个观察者从队列中移除
        EventBus.getDefault().unregister(this);
    }



    // --------不重要--------
    @OnOpen
    public void open(Session session) {
        System.out.println("打开一个连接，连上客户端了");
        sessionList.add(session);
    }
    @OnClose
    public void close(Session session) {
        System.out.println("断开一个连接，与客户端断开");
        sessionList.remove(session);
    }
    // ---------------------

    @OnMessage
    public void message(Session session, String message) throws Exception {
        System.out.println("客户端/浏览器，发来了消息");
    }
}
