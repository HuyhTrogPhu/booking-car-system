package com.bookingcar.dto.request.booking;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class OptionSeatUpdateRequest {

    private Long carId;
    private Long normal;
    private Long special;
}
