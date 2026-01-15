package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.TopicRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.TopicResponseDto;
import kg.nurtelecom.qa.ims.service.TopicService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/topic")
public class TopicController {
    private static final Logger log = LoggerFactory.getLogger(TopicController.class);
    private final TopicService topicService;
    public TopicController(TopicService topicService) {
        this.topicService = topicService;
    }
    @GetMapping
    public ResponseEntity<ApiResponse<List<TopicResponseDto>>> getAll() {
        log.info("GET /api/topic - Fetching all topics");
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Topics retrieved successfully", topicService.getAll()));
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TopicResponseDto>> getById(@PathVariable UUID id) {
        log.info("GET /api/topic/{} - Fetching topic by id", id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Topic found", topicService.getById(id)));
    }
    @PostMapping
    public ResponseEntity<ApiResponse<TopicResponseDto>> create(@Valid @RequestBody TopicRequestDto dto) {
        log.info("POST /api/topic - Creating new topic: {}", dto.topicName());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("Topic created successfully", topicService.create(dto)));
    }
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TopicResponseDto>> update(@PathVariable UUID id, @RequestBody TopicRequestDto dto) {
        log.info("PUT /api/topic/{} - Updating topic", id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Topic updated successfully", topicService.update(id, dto)));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        log.info("DELETE /api/topic/{} - Deleting topic", id);
        topicService.delete(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Topic deleted successfully"));
    }
    @DeleteMapping
    public ResponseEntity<ApiResponse<Void>> deleteAll() {
        log.warn("DELETE /api/topic - Deleting all topics");
        topicService.deleteAll();
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("All topics deleted successfully"));
    }
}