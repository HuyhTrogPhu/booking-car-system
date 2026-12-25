package com.bookingcar.dto.response.booking;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Data
@Getter
@Setter
public class BookingResponse {
    private Long customerId;
    private Long driverId;
    private Long sticketId;
    private Long promotionId;
    private Date bookingDate;
    private Double totalPrice;
    private String status;
    private String seatNumber;
    private String pickupPoint;
    private String dropoffPoint;
}
