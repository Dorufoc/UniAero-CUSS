package com.uniaero.terminal.controller;

import com.uniaero.terminal.client.CentralServerClient;
import com.uniaero.terminal.dto.CheckInRequest;
import com.uniaero.terminal.dto.CheckInResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * 值机终端本地接口。
 * 前端只打这个接口；它一方面驱动外设，另一方面转发到总服务器。
 */
@RestController
@RequestMapping("/api")
public class CheckInController {

    private final CentralServerClient centralClient;

    public CheckInController(CentralServerClient centralClient) {
        this.centralClient = centralClient;
    }

    @PostMapping("/checkin")
    public CheckInResponse checkIn(@RequestBody CheckInRequest req) {
        // TODO: 在这里调用外设服务（身份证读卡器、登机牌打印机、磁条读写器）

        // 调用总服务器拿座位/登机口
        Map<String, Object> body = CentralServerClient.body(req.getIdCard(), req.getFlightNo());
        Map<String, Object> resp = centralClient.forwardCheckIn(body);

        Object seatObj = resp.get("seatNo");
        Object gateObj = resp.get("gate");
        String seatNo = seatObj == null ? "12A" : seatObj.toString();
        String gate = gateObj == null ? "E12" : gateObj.toString();
        return new CheckInResponse(seatNo, gate);
    }
}
