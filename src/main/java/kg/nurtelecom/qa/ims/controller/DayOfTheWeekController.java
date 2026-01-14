package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.DayOfTheWeekRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.DayOfTheWeekResponseDto;
import kg.nurtelecom.qa.ims.service.DayOfTheWeekService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/day-of-the-week")
public class DayOfTheWeekController {
    private static final Logger log = LoggerFactory.getLogger(DayOfTheWeekController.class);
    private final DayOfTheWeekService dayOfTheWeekService;

    public DayOfTheWeekController(DayOfTheWeekService dayOfTheWeekService) {
        this.dayOfTheWeekService = dayOfTheWeekService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<DayOfTheWeekResponseDto>>> getAll() {
        log.info("GET /api/day-of-the-week - Fetching all days of the week");
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Days retrieved successfully", dayOfTheWeekService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DayOfTheWeekResponseDto>> getById(@PathVariable UUID id) {
        log.info("GET /api/day-of-the-week/{} - Fetching day by id", id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Day found", dayOfTheWeekService.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<DayOfTheWeekResponseDto>> create(@Valid @RequestBody DayOfTheWeekRequestDto dto) {
        log.info("POST /api/day-of-the-week - Creating new day: {}", dto.dayWeekName());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("Day created successfully", dayOfTheWeekService.create(dto)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DayOfTheWeekResponseDto>> update(@PathVariable UUID id, @RequestBody DayOfTheWeekRequestDto dto) {
        log.info("PUT /api/day-of-the-week/{} - Updating day", id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Day updated successfully", dayOfTheWeekService.update(id, dto)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        log.info("DELETE /api/day-of-the-week/{} - Deleting day", id);
        dayOfTheWeekService.delete(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Day deleted successfully"));
    }

    @DeleteMapping
    public ResponseEntity<ApiResponse<Void>> deleteAll() {
        log.warn("DELETE /api/day-of-the-week - Deleting all days");
        dayOfTheWeekService.deleteAll();
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("All days deleted successfully"));
    }
}