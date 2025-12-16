package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.TopicRequestDto;
import kg.nurtelecom.qa.ims.dto.response.TopicResponseDto;
import kg.nurtelecom.qa.ims.model.Topic;

import java.time.LocalDateTime;

public class TopicMapper {

    public static Topic toEntity(TopicRequestDto dto) {
        Topic topic = new Topic();
        topic.setName(dto.getName());
        topic.setDeleted(false);
        topic.setCreatedAt(LocalDateTime.now());
        topic.setUpdatedAt(LocalDateTime.now());
        return topic;
    }

    public static TopicResponseDto toDto(Topic topic) {
        TopicResponseDto dto = new TopicResponseDto();
        dto.setId(topic.getId());
        dto.setName(topic.getName());
        dto.setDeleted(topic.getDeleted());
        dto.setCreatedAt(topic.getCreatedAt());
        dto.setUpdatedAt(topic.getUpdatedAt());
        return dto;
    }

    public static void updateEntity(Topic topic, TopicRequestDto dto) {
        topic.setName(dto.getName());
        topic.setUpdatedAt(LocalDateTime.now());
    }
}