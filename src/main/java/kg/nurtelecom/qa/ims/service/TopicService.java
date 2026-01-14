package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.TopicRequestDto;
import kg.nurtelecom.qa.ims.dto.response.TopicResponseDto;
import java.util.List;
import java.util.UUID;

public interface TopicService {
    List<TopicResponseDto> getAll();
    TopicResponseDto getById(UUID id);
    TopicResponseDto create(TopicRequestDto dto);
    TopicResponseDto update(UUID id, TopicRequestDto dto);
    void delete(UUID id);
    void deleteAll();
}