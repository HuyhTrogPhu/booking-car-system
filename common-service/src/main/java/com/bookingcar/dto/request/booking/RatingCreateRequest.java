package com.bookingcar.dto.request.booking;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class RatingCreateRequest {
    private Long bookingId;
    private Long customerId;
    private Long driverId;
    private Integer rating;
    private String comment;
}
