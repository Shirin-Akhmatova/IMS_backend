package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.SelectionTestRequestDto;
import kg.nurtelecom.qa.ims.dto.response.SelectionTestResponseDto;
import kg.nurtelecom.qa.ims.service.SelectionTestService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/selection-tests")
public class SelectionTestController {

    private final SelectionTestService selectionTestService;

    public SelectionTestController(SelectionTestService selectionTestService) {
        this.selectionTestService = selectionTestService;
    }

    @GetMapping
    public ResponseEntity<List<SelectionTestResponseDto>> getAll() {
        return ResponseEntity.ok(selectionTestService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SelectionTestResponseDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(selectionTestService.getById(id));
    }

    @PostMapping
    public ResponseEntity<SelectionTestResponseDto> create(@Valid @RequestBody SelectionTestRequestDto dto) {
        SelectionTestResponseDto created = selectionTestService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SelectionTestResponseDto> update(
            @PathVariable UUID id,
            @Valid @RequestBody SelectionTestRequestDto dto
    ) {
        return ResponseEntity.ok(selectionTestService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        selectionTestService.delete(id);
        return ResponseEntity.noContent().build();
    }
}