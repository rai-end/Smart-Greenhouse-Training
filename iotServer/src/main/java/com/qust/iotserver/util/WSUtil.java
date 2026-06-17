package com.qust.iotserver.util;

import javax.websocket.Session;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class WSUtil {
    /**
     * 计算机网络：最底层：物理层 ------ 网线
     *           第二层：数据链路层 --- 交换机
     *           第三层：网络层 ------ 路由器 wifi ip地址
     *           第四层：传输层 ------ 电脑/手机/设备 tcp可靠 udp不可靠（电影视频，长画面）
     *           第五层：应用层 ------ 软件
     *           */

    // websocket发送消息
    public static void sendClient(Session session, String json) {
        try {
            session.getBasicRemote().sendText(json);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static String ip() {
        try (final DatagramSocket socket = new DatagramSocket()) {
            socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
            InetAddress ip = socket.getLocalAddress();
            return ip.getHostAddress();
        } catch (Exception e) {
            return "127.0.0.1";
        }
    }

    public static int port() {
        return 8080;
    }

    public static String localHttpIP() {
        return "http://" + ip() + ":" + port();
    }

}