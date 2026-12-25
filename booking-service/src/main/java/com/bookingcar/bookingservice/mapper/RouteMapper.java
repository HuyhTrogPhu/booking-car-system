package com.bookingcar.bookingservice.mapper;

import com.bookingcar.bookingservice.entity.Route;
import com.bookingcar.dto.request.booking.RouteCreateRequest;
import com.bookingcar.dto.request.booking.RouteUpdateRequest;
import com.bookingcar.dto.response.booking.RouteResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RouteMapper {
    @Mapping(target = "id", ignore = true)
    Route toRoute(RouteCreateRequest request);

    RouteResponse toRouteResponse(Route route);

    @Mapping(target = "id", ignore = true)
    void updateRoute(RouteUpdateRequest request, @MappingTarget Route route);

    List<RouteResponse> toRouteResponseList(List<Route> routes);
}
