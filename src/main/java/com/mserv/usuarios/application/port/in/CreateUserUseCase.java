package com.mserv.usuarios.application.port.in;

import com.mserv.usuarios.domain.model.User;

public interface CreateUserUseCase {
    User createUser(String email, User user);
}
