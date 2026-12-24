package com.uniaero.terminal.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/** 与总服务器 (central-server) 通信的 WebClient 封装。 */
@Component
public class CentralServerClient {

    private final WebClient webClient;

    public CentralServerClient(@Value("${central.server.base-url}") String baseUrl) {
        this.webClient = WebClient.builder().baseUrl(baseUrl).build();
    }

    /**
     * 转发值机请求到总服务器。
     * 总服务器返回结构：{ code:0, data:{ seatNo, gate } }，这里解包后返回 data 部分。
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public Map<String, Object> forwardCheckIn(Map<String, Object> body) {
        Map resp = webClient.post()
                .uri("/api/checkin")
                .bodyValue(body)
                .retrieve()
                .bodyToMono(Map.class)
                .block();
        if (resp == null) {
            return Collections.emptyMap();
        }
        Object data = resp.get("data");
        if (data instanceof Map) {
            return (Map<String, Object>) data;
        }
        return Collections.emptyMap();
    }

    /** 方便上层调用方构造请求体的工厂方法。 */
    public static Map<String, Object> body(String idCard, String flightNo) {
        Map<String, Object> m = new HashMap<>();
        m.put("idCard", idCard);
        m.put("flightNo", flightNo);
        return m;
    }
}
