package com.bookingcar.dto.request.booking;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class OptionSeatCreateRequest {

    private Long carId;
    private Long normal;
    private Long special;
}
