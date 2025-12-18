package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.TopicRequestDto;
import kg.nurtelecom.qa.ims.dto.response.TopicResponseDto;

import java.util.List;
import java.util.UUID;

public interface TopicService {

    TopicResponseDto getTopicById(UUID id);

    List<TopicResponseDto> getAllTopics();

    TopicResponseDto createTopic(TopicRequestDto dto);

    TopicResponseDto updateTopic(UUID id, TopicRequestDto dto);

    void deleteTopic(UUID id);

    void deleteAllTopics();
}
