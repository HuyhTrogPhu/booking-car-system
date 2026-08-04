package com.bookingcar.dto.request.booking;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class RouteCreateRequest {


    private String to;

    private String from;

    private Double distance;

}
