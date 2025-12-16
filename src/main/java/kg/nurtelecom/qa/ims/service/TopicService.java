package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.TopicRequestDto;
import kg.nurtelecom.qa.ims.dto.response.TopicResponseDto;

import java.util.List;

public interface TopicService {

    TopicResponseDto getById(Long id);
    List<TopicResponseDto> findAll();
    TopicResponseDto save(TopicRequestDto dto);
    TopicResponseDto update(Long id, TopicRequestDto dto);
    void delete(Long id);
    void deleteAll();
}