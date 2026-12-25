package com.bookingcar.dto.response.booking;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class OptionSeatResponse {

    private Long carId;
    private Long normal;
    private Long special;
}
