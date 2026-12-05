package ru.mephi.hbs.booking.mapper.impl;

import jakarta.annotation.Nonnull;
import ru.mephi.hbs.booking.annotation.Mapper;
import ru.mephi.hbs.booking.enums.UserRole;
import ru.mephi.hbs.booking.mapper.ToApiMapper;
import ru.mephi.hbs.booking.model.api.response.CreateUserApiResponse;
import ru.mephi.hbs.booking.model.sql.response.CreateUserSqlResponse;

@Mapper
public class CreateUserApiMapper implements ToApiMapper<CreateUserSqlResponse, CreateUserApiResponse> {

    @Override
    public CreateUserApiResponse toApi(@Nonnull CreateUserSqlResponse source) {
        return CreateUserApiResponse.builder()
                .id(source.id())
                .username(source.username())
                .role(UserRole.valueOf(source.role()))
                .build();
    }

}
