package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserDao {
    List<User> findAll();
    Optional<User> findById(UUID id);
    User save(User user);
    User update(User user);
    void delete(UUID id);
}