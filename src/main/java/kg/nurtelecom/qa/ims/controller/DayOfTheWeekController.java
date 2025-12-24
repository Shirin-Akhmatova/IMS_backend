package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.DayOfTheWeekRequestDto;
import kg.nurtelecom.qa.ims.dto.response.DayOfTheWeekResponseDto;
import kg.nurtelecom.qa.ims.service.DayOfTheWeekService;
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
    public List<DayOfTheWeekResponseDto> getAll() {
        return dayOfTheWeekService.getAllDaysOfTheWeek();
    }

    @GetMapping("/{id}")
    public DayOfTheWeekResponseDto get(@PathVariable UUID id) {
        return dayOfTheWeekService.getDayOfTheWeekById(id);
    }

    @PostMapping
    public DayOfTheWeekResponseDto create(@Valid @RequestBody DayOfTheWeekRequestDto dto) {
        return dayOfTheWeekService.createDayOfTheWeek(dto);
    }

    @PutMapping("/{id}")
    public DayOfTheWeekResponseDto update(@PathVariable UUID id, @RequestBody DayOfTheWeekRequestDto dto) {
        return dayOfTheWeekService.updateDayOfTheWeek(id, dto);
    }

    @DeleteMapping
    public void deleteAll() {
        dayOfTheWeekService.deleteAllDaysOfTheWeek();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        dayOfTheWeekService.deleteDayOfTheWeek(id);
    }
}
