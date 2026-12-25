package com.bookingcar.bookingservice.mapper;

import com.bookingcar.bookingservice.entity.Car;
import com.bookingcar.dto.request.booking.CarCreateRequest;
import com.bookingcar.dto.request.booking.CarUpdateRequest;
import com.bookingcar.dto.response.booking.CarResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CarMapper {
    @Mapping(target = "id", ignore = true)
    Car toCar(CarCreateRequest request);

    CarResponse toCarResponse(Car car);

    @Mapping(target = "id", ignore = true)
    void updateCar(CarUpdateRequest request, @MappingTarget Car car);

    List<CarResponse> toCarResponseList(List<Car> cars);
}
