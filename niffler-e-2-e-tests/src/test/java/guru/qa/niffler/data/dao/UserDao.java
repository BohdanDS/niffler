package guru.qa.niffler.data.dao;

import guru.qa.niffler.data.entity.spend.UserEntity;

import java.util.Optional;
import java.util.UUID;

public interface UserDao {

    UserEntity create(UserEntity user);

    Optional<UserEntity> findById(UUID id);

    Optional<UserEntity> findByUsername(String username);

    void deleteUser(UserEntity user);
}
