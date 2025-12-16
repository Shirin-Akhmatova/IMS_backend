package kg.nurtelecom.qa.ims.controller;

import kg.nurtelecom.qa.ims.dto.request.DateOfTheWeekRequestDto;
import kg.nurtelecom.qa.ims.dto.response.DateOfTheWeekResponseDto;
import kg.nurtelecom.qa.ims.service.DateOfTheWeekService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/date-of-the-week")
public class DateOfTheWeekController {

    private final DateOfTheWeekService dateOfTheWeekService;

    public DateOfTheWeekController(DateOfTheWeekService dateOfTheWeekService) {
        this.dateOfTheWeekService = dateOfTheWeekService;
    }

    @PostMapping
    public DateOfTheWeekResponseDto create(@RequestBody DateOfTheWeekRequestDto dto) {
        return dateOfTheWeekService.save(dto);
    }

    @GetMapping("/{id}")
    public DateOfTheWeekResponseDto get(@PathVariable Long id) {
        return dateOfTheWeekService.getById(id);
    }

    @GetMapping
    public List<DateOfTheWeekResponseDto> getAll() {
        return dateOfTheWeekService.findAll();
    }

    @PutMapping("/{id}")
    public DateOfTheWeekResponseDto update(@PathVariable Long id, @RequestBody DateOfTheWeekRequestDto dto) {
        return dateOfTheWeekService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        dateOfTheWeekService.delete(id);
    }

    @DeleteMapping
    public void deleteAll() {
        dateOfTheWeekService.deleteAll();
    }
}