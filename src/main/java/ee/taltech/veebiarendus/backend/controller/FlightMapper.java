package ee.taltech.veebiarendus.backend.controller;

import ee.taltech.veebiarendus.backend.entity.Flight;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface FlightMapper {

    FlightMapper INSTANCE = Mappers.getMapper(FlightMapper.class);
    FlightDto entityToFlightDto(Flight entity);
    @Mapping(target = "id", ignore = true)
    Flight dtoToFlightEntity(FlightDto dto);
}
