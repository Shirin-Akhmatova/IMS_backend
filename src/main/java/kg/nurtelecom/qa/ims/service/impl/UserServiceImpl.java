package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.UserRequestDto;
import kg.nurtelecom.qa.ims.dto.response.UserResponseDto;
import kg.nurtelecom.qa.ims.exception.AlreadyExistsException;
import kg.nurtelecom.qa.ims.exception.EntityNotFoundException;
import kg.nurtelecom.qa.ims.mapper.UserMapper;
import kg.nurtelecom.qa.ims.model.User;
import kg.nurtelecom.qa.ims.repository.UserDao;
import kg.nurtelecom.qa.ims.repository.RoleDao; // Добавлено
import kg.nurtelecom.qa.ims.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);
    private final UserDao userDao;
    private final RoleDao roleDao;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserDao userDao, RoleDao roleDao, PasswordEncoder passwordEncoder) {
        this.userDao = userDao;
        this.roleDao = roleDao;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<UserResponseDto> find() {
        log.info("[UserService] action=getAll - start");
        List<User> users = userDao.findAll();
        log.info("[UserService] action=getAll - success, count={}", users.size());
        return UserMapper.toDtoList(users);
    }

    @Override
    public UserResponseDto findById(UUID id) {
        log.info("[UserService] action=getById - start, id={}", id);
        User user = userDao.findById(id)
                .orElseThrow(() -> {
                    log.warn("[UserService] action=getById - not_found, id={}", id);
                    return new EntityNotFoundException("User not found with id: ", id);
                });
        log.info("[UserService] action=getById - success, id={}", id);
        return UserMapper.toDto(user);
    }

    @Override
    public UserResponseDto save(UserRequestDto userDto) {
        log.info("[UserService] action=create - start, username={}", userDto.username());
        if (userDao.existsByUsername(userDto.username())) {
            log.warn("[UserService] action=create - username already exists, username={}",
                    userDto.username());
            throw new AlreadyExistsException(userDto.username());
        }

        try {
            var role = roleDao.findById(userDto.roleId())
                    .orElseThrow(() -> new EntityNotFoundException("Role not found with id: ", userDto.roleId()));

            User userToSave = UserMapper.toEntity(userDto);
            userToSave.setRole(role);

            String encodedPassword = passwordEncoder.encode(userDto.password());
            userToSave.setPassword(encodedPassword);

            User saved = userDao.save(userToSave);
            log.info("[UserService] action=create - success, id={}, username={}",
                    saved.getId(), saved.getUsername());
            return UserMapper.toDto(saved);
        } catch (DataIntegrityViolationException e) {
            log.error("[UserService] action=create - database conflict, username={}, error={}",
                    userDto.username(), e.getMessage());
            throw new AlreadyExistsException(userDto.username());
        }
    }

    @Override
    public UserResponseDto update(UUID id, UserRequestDto userDto) {
        log.info("[UserService] action=update - start, id={}", id);
        User existing = userDao.findById(id)
                .orElseThrow(() -> {
                    log.warn("[UserService] action=update - not_found, id={}", id);
                    return new EntityNotFoundException("User", id);
                });

        if (userDto.username() != null && !userDto.username().equals(existing.getUsername())) {
            if (userDao.existsByUsernameAndIdNot(userDto.username(), id)) {
                log.warn("[UserService] action=update - username already exists, username={}, id={}",
                        userDto.username(), id);
                throw new AlreadyExistsException(userDto.username());
            }
        }

        UserMapper.updateEntity(existing, userDto);

        if (userDto.roleId() != null) {
            var role = roleDao.findById(userDto.roleId())
                    .orElseThrow(() -> new EntityNotFoundException("Role not found with id: ", userDto.roleId()));
            existing.setRole(role);
        }

        User updated = userDao.update(existing);
        log.info("[UserService] action=update - success, id={}", id);
        return UserMapper.toDto(updated);
    }

    @Override
    public void delete(UUID id) {
        log.info("[UserService] action=delete - start, id={}", id);
        if (!userDao.existsById(id)) {
            log.warn("[UserService] action=delete - not_found, id={}", id);
            throw new EntityNotFoundException("User", id);
        }
        userDao.delete(id);
        log.info("[UserService] action=delete - success, id={}", id);
    }
}