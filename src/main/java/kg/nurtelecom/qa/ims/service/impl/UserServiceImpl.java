package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.UserRequestDto;
import kg.nurtelecom.qa.ims.dto.response.UserResponseDto;
import kg.nurtelecom.qa.ims.mapper.UserMapper;
import kg.nurtelecom.qa.ims.model.User;
import kg.nurtelecom.qa.ims.repository.UserDao;
import kg.nurtelecom.qa.ims.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);
    private final UserDao userDao;

    public UserServiceImpl(UserDao userDao) {
        this.userDao = userDao;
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
                    return new RuntimeException("User not found with id: " + id);
                });
        log.info("[UserService] action=getById - success, id={}", id);
        return UserMapper.toDto(user);
    }

    @Override
    public UserResponseDto save(UserRequestDto userDto) {
        log.info("[UserService] action=create - start, username={}", userDto.username());
        User user = UserMapper.toEntity(userDto);
        User savedUser = userDao.save(user);
        log.info("[UserService] action=create - success, id={}, username={}",
                user.getId(), user.getCreatedAt());
        return UserMapper.toDto(savedUser);
    }

    @Override
    public UserResponseDto update(UUID id, UserRequestDto userDto) {
        log.info("[UserService] action=update - start, id={}", id);
        User existingUser = userDao.findById(id)
                .orElseThrow(() -> {
                    log.warn("[UserService] action=update - not_found, id={}", id);

                    return new RuntimeException("User not found with id: " + id);
                });

        User userToUpdate = UserMapper.toEntity(userDto);
        userToUpdate.setId(id);
        userToUpdate.setCreatedAt(existingUser.getCreatedAt());
        User updatedUser = userDao.update(userToUpdate);
        log.info("[UserService] action=update - success, id={}", id);
        return UserMapper.toDto(updatedUser);
    }

    @Override
    public void delete(UUID id) {
        log.info("[UserService] action=delete - start, id={}", id);
        userDao.delete(id);
        log.info("[UserService] action=delete - success, id={}", id);
    }
}