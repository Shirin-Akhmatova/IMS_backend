package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.DayOfTheWeekRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.DayOfTheWeekResponseDto;
import kg.nurtelecom.qa.ims.service.DayOfTheWeekService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/day-of-the-week")
public class DayOfTheWeekController {

    private final DayOfTheWeekService dayOfTheWeekService;

    public DayOfTheWeekController(DayOfTheWeekService dayOfTheWeekService) {
        this.dayOfTheWeekService = dayOfTheWeekService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<DayOfTheWeekResponseDto>>> getAll() {
        return ResponseEntity.ok(dayOfTheWeekService.getAllDaysOfTheWeek());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DayOfTheWeekResponseDto>> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(dayOfTheWeekService.getDayOfTheWeekById(id));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<DayOfTheWeekResponseDto>> create(@Valid @RequestBody DayOfTheWeekRequestDto dto) {
        return new ResponseEntity<>(dayOfTheWeekService.createDayOfTheWeek(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DayOfTheWeekResponseDto>> update(@PathVariable UUID id, @RequestBody DayOfTheWeekRequestDto dto) {
        return ResponseEntity.ok(dayOfTheWeekService.updateDayOfTheWeek(id, dto));
    }

    @DeleteMapping
    public ResponseEntity<ApiResponse<Void>> deleteAll() {
        return ResponseEntity.ok(dayOfTheWeekService.deleteAllDaysOfTheWeek());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        return ResponseEntity.ok(dayOfTheWeekService.deleteDayOfTheWeek(id));
    }
}
