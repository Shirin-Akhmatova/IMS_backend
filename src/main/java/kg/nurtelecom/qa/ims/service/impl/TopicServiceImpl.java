package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.TopicRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.TopicResponseDto;
import kg.nurtelecom.qa.ims.exception.EntityNotFoundException;
import kg.nurtelecom.qa.ims.mapper.TopicMapper;
import kg.nurtelecom.qa.ims.model.Topic;
import kg.nurtelecom.qa.ims.repository.TopicDao;
import kg.nurtelecom.qa.ims.service.TopicService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TopicServiceImpl implements TopicService {

    private final TopicDao topicDao;

    public TopicServiceImpl(TopicDao topicDao) {
        this.topicDao = topicDao;
    }

    @Override
    public ApiResponse<TopicResponseDto> getTopicById(UUID id) {
        Topic topic = topicDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Topic not found", id));
        return new ApiResponse<>("Topic retrieved successfully", TopicMapper.toDto(topic));
    }

    @Override
    public ApiResponse<List<TopicResponseDto>> getAllTopics() {
        List<TopicResponseDto> topics = topicDao.findAll().stream()
                .map(TopicMapper::toDto)
                .collect(Collectors.toList());
        return new ApiResponse<>("All topics retrieved successfully", topics);
    }

    @Override
    public ApiResponse<TopicResponseDto> createTopic(TopicRequestDto dto) {
        Topic topic = TopicMapper.toEntity(dto);
        Topic savedTopic = topicDao.save(topic);
        return new ApiResponse<>("Topic created successfully", TopicMapper.toDto(savedTopic));
    }

    @Override
    public ApiResponse<TopicResponseDto> updateTopic(UUID id, TopicRequestDto dto) {
        Topic topic = topicDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Topic not found", id));
        TopicMapper.updateEntity(topic, dto);
        Topic updatedTopic = topicDao.update(id, topic);
        return new ApiResponse<>("Topic updated successfully", TopicMapper.toDto(updatedTopic));
    }

    @Override
    public ApiResponse<Void> deleteTopic(UUID id) {
        if (topicDao.findById(id).isEmpty()) {
            throw new RuntimeException("Topic not found");
        }
        topicDao.deleteById(id);
        return new ApiResponse<>("Topic deleted successfully", null);
    }

    @Override
    public ApiResponse<Void> deleteAllTopics() {
        topicDao.deleteAll();
        return new ApiResponse<>("All topics deleted successfully", null);
    }
}
