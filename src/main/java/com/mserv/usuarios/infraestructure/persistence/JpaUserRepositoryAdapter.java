package com.mserv.usuarios.infraestructure.persistence;

import com.mserv.usuarios.application.port.out.UserRepositoryPort;
import com.mserv.usuarios.domain.model.User;
import com.mserv.usuarios.infraestructure.persistence.entity.UserEntity;
import com.mserv.usuarios.infraestructure.persistence.mapper.UserMapper;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

@Repository
public class JpaUserRepositoryAdapter implements UserRepositoryPort {

    private final SpringDataUserRepository springDataUserRepository;
    private final UserMapper userMapper;

    public JpaUserRepositoryAdapter(SpringDataUserRepository springDataUserRepository, UserMapper userMapper) {
        this.springDataUserRepository = springDataUserRepository;
        this.userMapper = userMapper;
    }

    @Override
    @Transactional
    public User save(User user) {
        UserEntity entity = userMapper.toEntity(user);
        UserEntity persisted = springDataUserRepository.save(entity);
        return userMapper.toDomain(persisted);
    }
}
