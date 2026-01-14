package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.TopicRequestDto;
import kg.nurtelecom.qa.ims.dto.response.TopicResponseDto;
import kg.nurtelecom.qa.ims.model.Topic;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TopicMapper {

    public static Topic toEntity(TopicRequestDto request) {
        Topic topic = new Topic();
        topic.setName(request.topicName());
        topic.setDeleted(false);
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

    public static List<TopicResponseDto> toDtoList(List<Topic> topics) {
        List<TopicResponseDto> dtoList = new ArrayList<>();
        if (topics != null) {
            for (Topic topic : topics) {
                dtoList.add(toDto(topic));
            }
        }
        return dtoList;
    }

    public static void updateEntityFromRequest(Topic topic, TopicRequestDto dto) {
        topic.setName(dto.topicName());
        topic.setUpdatedAt(LocalDateTime.now());
    }
}