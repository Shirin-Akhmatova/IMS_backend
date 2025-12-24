package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.TopicRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.TopicResponseDto;

import java.util.List;
import java.util.UUID;

public interface TopicService {

    ApiResponse<TopicResponseDto> getTopicById(UUID id);

    ApiResponse<List<TopicResponseDto>> getAllTopics();

    ApiResponse<TopicResponseDto> createTopic(TopicRequestDto dto);

    ApiResponse<TopicResponseDto> updateTopic(UUID id, TopicRequestDto dto);

    ApiResponse<Void> deleteTopic(UUID id);

    ApiResponse<Void> deleteAllTopics();
}
