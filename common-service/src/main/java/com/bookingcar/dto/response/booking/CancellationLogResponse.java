package com.bookingcar.dto.response.booking;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Data
@Getter
@Setter
public class CancellationLogResponse {
    private Long bookingId;
    private String reason;
    private String cancelBy;
    private Date cancelTime;
    private Double refundAmount;
}
