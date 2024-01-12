package ee.taltech.veebiarendus.backend.controller;

import ee.taltech.veebiarendus.backend.entity.Booking;
import org.mapstruct.factory.Mappers;

public interface BookingMapper {
    BookingMapper INSTANCE = Mappers.getMapper(BookingMapper.class);

    BookingDto entityToDto(Booking entity);
    Booking dtoToEntity(BookingDto dto);
}
