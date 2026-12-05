package ru.mephi.hbs.booking.repository;

public interface DeleteUserRepository {

    boolean lockUser(long id);

    boolean deleteUser(long id);

}
