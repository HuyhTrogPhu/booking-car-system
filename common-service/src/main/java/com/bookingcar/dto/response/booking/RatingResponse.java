package com.bookingcar.dto.response.booking;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class RatingResponse {
    private Long bookingId;
    private Long customerId;
    private Long driverId;
    private Integer rating;
    private String comment;
}
