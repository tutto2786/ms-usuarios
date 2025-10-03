package com.mserv.usuarios.infraestructure.persistence.mapper;

import com.mserv.usuarios.domain.model.User;
import com.mserv.usuarios.infraestructure.persistence.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring", uses = { ProfileMapper.class })
public interface UserMapper {
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    @Mapping(target="profile", source= "profile")
    UserEntity toEntity(User user);

    @Mapper(componentModel = "spring", uses = { ProfileMapper.class })
    User toDomain(UserEntity userEntity);

}
