package com.bookingcar.dto.request.booking;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class CarCreateRequest {

    private String carNumber;
    private String carType;
    private Long routeId;
    private Long seats;
}
