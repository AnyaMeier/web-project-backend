package ee.taltech.veebiarendus.backend.controller;

import ee.taltech.veebiarendus.backend.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserMapper {

    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);
    UserDto entityToUserDto(User entity);
    @Mapping(target = "id", ignore = true)
    User dtoToUserEntity(UserDto dto);
}
