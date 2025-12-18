package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.UserRequestDto;
import kg.nurtelecom.qa.ims.dto.response.UserResponseDto;
import kg.nurtelecom.qa.ims.mapper.UserMapper;
import kg.nurtelecom.qa.ims.model.User;
import kg.nurtelecom.qa.ims.repository.UserDao;
import kg.nurtelecom.qa.ims.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    private final UserDao userDao;

    public UserServiceImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    public List<UserResponseDto> find() {
        List<User> users = userDao.findAll();
        return UserMapper.toDtoList(users);
    }

    @Override
    public UserResponseDto findById(UUID id) {
        User user = userDao.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        return UserMapper.toDto(user);
    }

    @Override
    public UserResponseDto save(UserRequestDto userDto) {
        User user = UserMapper.toEntity(userDto);
        User savedUser = userDao.save(user);
        return UserMapper.toDto(savedUser);
    }

    @Override
    public UserResponseDto update(UUID id, UserRequestDto userDto) {
        User existingUser = userDao.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        User userToUpdate = UserMapper.toEntity(userDto);
        userToUpdate.setId(id);
        userToUpdate.setCreatedAt(existingUser.getCreatedAt());

        User updatedUser = userDao.update(userToUpdate);
        return UserMapper.toDto(updatedUser);
    }

    @Override
    public void delete(UUID id) {
        userDao.delete(id);
    }
}