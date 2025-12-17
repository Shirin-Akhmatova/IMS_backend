package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.UserRequestDto;
import kg.nurtelecom.qa.ims.dto.response.UserResponseDto;

import java.util.List;
import java.util.UUID;

public interface UserService {
    List<UserResponseDto> find();
    UserResponseDto findById(UUID id);
    UserResponseDto save(UserRequestDto userDto);
    UserResponseDto update(UUID id, UserRequestDto userDto);
    void delete(UUID id);
}