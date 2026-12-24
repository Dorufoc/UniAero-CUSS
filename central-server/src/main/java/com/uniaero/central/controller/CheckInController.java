package com.uniaero.central.controller;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

/**
 * 总服务器对外提供的值机接口。
 * 目前是 mock：随机分配座位与登机口，后续接 MySQL 真实航班/旅客/座位表。
 */
@RestController
@RequestMapping("/api")
public class CheckInController {

    @PostMapping("/checkin")
    public Result<CheckInResult> checkIn(@RequestBody Map<String, Object> body) {
        int row = ThreadLocalRandom.current().nextInt(1, 31);
        char col = "ABCDEF".charAt(ThreadLocalRandom.current().nextInt(6));
        String seatNo = row + "" + col;
        String gate = "E" + ThreadLocalRandom.current().nextInt(1, 30);
        return Result.ok(new CheckInResult(seatNo, gate));
    }

    @Data
    @AllArgsConstructor
    public static class CheckInResult {
        private String seatNo;
        private String gate;
    }

    @Data
    @AllArgsConstructor
    public static class Result<T> {
        private int code;
        private T data;
        public static <T> Result<T> ok(T t) { return new Result<>(0, t); }
    }
}
