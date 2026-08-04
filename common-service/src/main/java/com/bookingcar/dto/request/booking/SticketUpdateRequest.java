package com.bookingcar.dto.request.booking;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Data
@Setter
@Getter
public class SticketUpdateRequest {
    private Long carId;
    private Long routeId;
    private Long driverId;
    private Date runningDate;
    private Date runningTime;
    private Double price;
    private Integer availableSeats;
    private String sticketStatus;
}
