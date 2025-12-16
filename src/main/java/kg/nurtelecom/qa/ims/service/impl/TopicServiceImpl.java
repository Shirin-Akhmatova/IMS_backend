package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.TopicRequestDto;
import kg.nurtelecom.qa.ims.dto.response.TopicResponseDto;
import kg.nurtelecom.qa.ims.mapper.TopicMapper;
import kg.nurtelecom.qa.ims.model.Topic;
import kg.nurtelecom.qa.ims.repository.TopicDao;
import kg.nurtelecom.qa.ims.service.TopicService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TopicServiceImpl implements TopicService {

    private final TopicDao topicDao;

    public TopicServiceImpl(TopicDao topicDao) {
        this.topicDao = topicDao;
    }

    @Override
    public TopicResponseDto getById(Long id) {
        Topic topic = topicDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Topic not found"));
        return TopicMapper.toDto(topic);
    }

    @Override
    public List<TopicResponseDto> findAll() {
        return topicDao.findAll().stream()
                .map(TopicMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public TopicResponseDto save(TopicRequestDto dto) {
        Topic topic = TopicMapper.toEntity(dto);
        Topic saved = topicDao.save(topic);
        return TopicMapper.toDto(saved);
    }

    @Override
    public TopicResponseDto update(Long id, TopicRequestDto dto) {
        Topic topic = topicDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Topic not found"));
        TopicMapper.updateEntity(topic, dto);
        Topic updated = topicDao.update(id, topic);
        return TopicMapper.toDto(updated);
    }

    @Override
    public void delete(Long id) {
        if (topicDao.findById(id).isEmpty()) {
            throw new RuntimeException("Topic not found");
        }
        topicDao.delete(id);
    }

    @Override
    public void deleteAll() {
        topicDao.deleteAll();
    }
}