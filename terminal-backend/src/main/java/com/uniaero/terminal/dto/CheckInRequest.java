package com.uniaero.terminal.dto;

import lombok.Data;

@Data
public class CheckInRequest {
    private String idCard;
    private String flightNo;
}
