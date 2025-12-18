package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.TopicRequestDto;
import kg.nurtelecom.qa.ims.dto.response.TopicResponseDto;
import kg.nurtelecom.qa.ims.model.Topic;

import java.time.LocalDateTime;

public class TopicMapper {

    public static Topic toEntity(TopicRequestDto dto) {
        Topic topic = new Topic();
        topic.setName(dto.topicName());
        topic.setDeleted(false);
        topic.setCreatedAt(LocalDateTime.now());
        topic.setUpdatedAt(LocalDateTime.now());
        return topic;
    }

    public static TopicResponseDto toDto(Topic topic) {
        return new TopicResponseDto(
                topic.getId(),
                topic.getName(),
                topic.getDeleted(),
                topic.getCreatedAt(),
                topic.getUpdatedAt()
        );
    }

    public static void updateEntity(Topic topic, TopicRequestDto dto) {
        topic.setName(dto.topicName());
        topic.setUpdatedAt(LocalDateTime.now());
    }
}
