package ru.mephi.hbs.booking.mapper.impl;

import jakarta.annotation.Nonnull;
import ru.mephi.hbs.booking.annotation.Mapper;
import ru.mephi.hbs.booking.enums.UserRole;
import ru.mephi.hbs.booking.mapper.ToApiMapper;
import ru.mephi.hbs.booking.model.api.response.UpdateUserApiResponse;
import ru.mephi.hbs.booking.model.sql.response.UpdateUserSqlResponse;

@Mapper
public class UpdateUserApiMapper implements ToApiMapper<UpdateUserSqlResponse, UpdateUserApiResponse> {

    @Override
    public UpdateUserApiResponse toApi(@Nonnull UpdateUserSqlResponse source) {
        return UpdateUserApiResponse.builder()
                .id(source.id())
                .username(source.username())
                .role(UserRole.valueOf(source.role()))
                .build();
    }

}
