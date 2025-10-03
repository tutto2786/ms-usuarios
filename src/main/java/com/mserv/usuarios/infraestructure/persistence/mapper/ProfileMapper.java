package com.mserv.usuarios.infraestructure.persistence.mapper;

import com.mserv.usuarios.domain.model.Profile;
import com.mserv.usuarios.infraestructure.persistence.entity.ProfileEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ProfileMapper {

    ProfileMapper INSTANCE = Mappers.getMapper(ProfileMapper.class);

    ProfileEntity toEntity(Profile profile);

    Profile toDomain(ProfileEntity entity);
}
