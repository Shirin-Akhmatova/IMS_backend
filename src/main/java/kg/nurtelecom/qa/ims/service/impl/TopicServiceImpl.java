package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.TopicRequestDto;
import kg.nurtelecom.qa.ims.dto.response.TopicResponseDto;
import kg.nurtelecom.qa.ims.exception.EntityNotFoundException;
import kg.nurtelecom.qa.ims.mapper.TopicMapper;
import kg.nurtelecom.qa.ims.model.Topic;
import kg.nurtelecom.qa.ims.repository.TopicDao;
import kg.nurtelecom.qa.ims.service.TopicService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class TopicServiceImpl implements TopicService {
    private static final Logger log = LoggerFactory.getLogger(TopicServiceImpl.class);
    private final TopicDao topicDao;
    public TopicServiceImpl(TopicDao topicDao) {
        this.topicDao = topicDao;
    }
    @Override
    public List<TopicResponseDto> getAll() {
        log.debug("Fetching all topics");
        List<TopicResponseDto> topics = TopicMapper.toDtoList(topicDao.findAll());
        log.info("Retrieved {} topics", topics.size());
        return topics;
    }
    @Override
    public TopicResponseDto getById(UUID id) {
        log.debug("Fetching topic by id: {}", id);
        Topic topic = topicDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Topic not found with id: ", id));
        log.info("Found topic: {}", topic.getName());
        return TopicMapper.toDto(topic);
    }
    @Override
    public TopicResponseDto create(TopicRequestDto dto) {
        log.debug("Creating new topic with title: {}", dto.topicName());
        Topic topic = topicDao.save(TopicMapper.toEntity(dto));
        log.info("Topic created successfully with id: {}", topic.getId());
        return TopicMapper.toDto(topic);
    }
    @Override
    public TopicResponseDto update(UUID id, TopicRequestDto dto) {
        log.debug("Updating topic with id: {}", id);
        Topic topic = topicDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Topic not found with id: ", id));
        TopicMapper.updateEntityFromRequest(topic, dto);
        Topic updatedTopic = topicDao.update(id, topic);
        log.info("Topic updated successfully: id={}, new title={}", id, dto.topicName());
        return TopicMapper.toDto(updatedTopic);
    }
    @Override
    public void delete(UUID id) {
        log.debug("Deleting topic with id: {}", id);
        Topic topic = topicDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Topic not found with id: ", id));
        topicDao.deleteById(id);
        log.info("Topic deleted successfully: id={}, title={}", id, topic.getName());
    }
    @Override
    public void deleteAll() {
        log.warn("Requesting to delete all topics from database");
        topicDao.deleteAll();
        log.info("All topics deleted successfully");
    }
}