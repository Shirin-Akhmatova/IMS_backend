package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserDao {
    List<User> findAll();
    Optional<User> findById(UUID id);
    Optional<User> findByUsername(String username);
    User save(User user);
    User update(User user);
    void delete(UUID id);
    boolean existsById(UUID id);
    boolean existsByUsername(String username);
    boolean existsByUsernameAndIdNot(String username, UUID excludeId);
}