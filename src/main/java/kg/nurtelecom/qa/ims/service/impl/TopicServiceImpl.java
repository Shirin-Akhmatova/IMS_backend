package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.TopicRequestDto;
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
    public TopicResponseDto getTopicById(UUID id) {
        Topic topic = topicDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Topic not found",id));
        return TopicMapper.toDto(topic);
    }

    @Override
    public List<TopicResponseDto> getAllTopics() {
        return topicDao.findAll().stream()
                .map(TopicMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public TopicResponseDto createTopic(TopicRequestDto dto) {
        Topic topic = TopicMapper.toEntity(dto);
        Topic savedTopic = topicDao.save(topic);
        return TopicMapper.toDto(savedTopic);
    }

    @Override
    public TopicResponseDto updateTopic(UUID id, TopicRequestDto dto) {
        Topic topic = topicDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Topic not found",id));
        TopicMapper.updateEntity(topic, dto);
        Topic updatedTopic = topicDao.update(id, topic);
        return TopicMapper.toDto(updatedTopic);
    }

    @Override
    public void deleteTopic(UUID id) {
        if (topicDao.findById(id).isEmpty()) {
            throw new RuntimeException("Topic not found");
        }
        topicDao.deleteById(id);
    }

    @Override
    public void deleteAllTopics() {
        topicDao.deleteAll();
    }
}
