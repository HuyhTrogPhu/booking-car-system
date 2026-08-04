package com.bookingcar.dto.response.booking;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class RouteResponse {

    private String to;
    private String from;
    private Double distance;
}
