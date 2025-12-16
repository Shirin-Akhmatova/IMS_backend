package kg.nurtelecom.qa.ims.controller;

import kg.nurtelecom.qa.ims.dto.request.TopicRequestDto;
import kg.nurtelecom.qa.ims.dto.response.TopicResponseDto;
import kg.nurtelecom.qa.ims.service.TopicService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/topic")
public class TopicController {

    private final TopicService topicService;

    public TopicController(TopicService topicService) {
        this.topicService = topicService;
    }

    @PostMapping
    public TopicResponseDto create(@RequestBody TopicRequestDto dto) {
        return topicService.save(dto);
    }

    @GetMapping("/{id}")
    public TopicResponseDto get(@PathVariable Long id) {
        return topicService.getById(id);
    }

    @GetMapping
    public List<TopicResponseDto> getAll() {
        return topicService.findAll();
    }

    @PutMapping("/{id}")
    public TopicResponseDto update(@PathVariable Long id, @RequestBody TopicRequestDto dto) {
        return topicService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        topicService.delete(id);
    }

    @DeleteMapping
    public void deleteAll() {
        topicService.deleteAll();
    }
}