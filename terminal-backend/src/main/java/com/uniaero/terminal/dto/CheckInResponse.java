package com.uniaero.terminal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CheckInResponse {
    private String seatNo;
    private String gate;
}
