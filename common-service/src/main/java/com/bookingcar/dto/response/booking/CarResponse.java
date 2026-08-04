package com.bookingcar.dto.response.booking;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class CarResponse {

    private String carNumber;
    private String carType;
    private Long routeId;
    private Long seats;
}
