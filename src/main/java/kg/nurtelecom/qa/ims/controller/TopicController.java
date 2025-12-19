package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.TopicRequestDto;
import kg.nurtelecom.qa.ims.dto.response.TopicResponseDto;
import kg.nurtelecom.qa.ims.service.TopicService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/topic")
public class TopicController {

    private final TopicService topicService;

    public TopicController(TopicService topicService) {
        this.topicService = topicService;
    }

    @GetMapping
    public List<TopicResponseDto> getAll() {
        return topicService.getAllTopics();
    }

    @GetMapping("/{id}")
    public TopicResponseDto get(@PathVariable UUID id) {
        return topicService.getTopicById(id);
    }

    @PostMapping
    public TopicResponseDto create(@Valid @RequestBody TopicRequestDto dto) {
        return topicService.createTopic(dto);
    }

    @PutMapping("/{id}")
    public TopicResponseDto update(@PathVariable UUID id, @RequestBody TopicRequestDto dto) {
        return topicService.updateTopic(id, dto);
    }

    @DeleteMapping
    public void deleteAll() {
        topicService.deleteAllTopics();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        topicService.deleteTopic(id);
    }
}
