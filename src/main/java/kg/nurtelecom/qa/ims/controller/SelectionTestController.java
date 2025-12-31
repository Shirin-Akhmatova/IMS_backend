package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.SelectionTestRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.SelectionTestResponseDto;
import kg.nurtelecom.qa.ims.service.SelectionTestService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/selection-tests")
public class SelectionTestController {

    private static final Logger log = LoggerFactory.getLogger(SelectionTestController.class);

    private final SelectionTestService selectionTestService;

    public SelectionTestController(SelectionTestService selectionTestService) {
        this.selectionTestService = selectionTestService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<SelectionTestResponseDto>>> getAll() {
        log.info("[SelectionTestController] action=getAll - start");
        List<SelectionTestResponseDto> result = selectionTestService.getAll();
        log.info("[SelectionTestController] action=getAll - success, count={}", result.size());
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Selection tests retrieved successfully", result));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SelectionTestResponseDto>> getById(@PathVariable UUID id) {
        log.info("[SelectionTestController] action=getById - start, id={}", id);
        SelectionTestResponseDto result = selectionTestService.getById(id);
        log.info("[SelectionTestController] action=getById - success, id={}", id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Selection test found", result));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<SelectionTestResponseDto>> create(@Valid @RequestBody SelectionTestRequestDto dto) {
        log.info("[SelectionTestController] action=create - start, candidateId={}", dto.candidateId());
        SelectionTestResponseDto result = selectionTestService.create(dto);
        log.info("[SelectionTestController] action=create - success, id={}", result.id());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("Selection test created successfully", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<SelectionTestResponseDto>> update(
            @PathVariable UUID id,
            @Valid @RequestBody SelectionTestRequestDto dto
    ) {
        log.info("[SelectionTestController] action=update - start, id={}", id);
        SelectionTestResponseDto result = selectionTestService.update(id, dto);
        log.info("[SelectionTestController] action=update - success, id={}", id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Selection test updated successfully", result));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        log.info("[SelectionTestController] action=delete - start, id={}", id);
        selectionTestService.delete(id);
        log.info("[SelectionTestController] action=delete - success, id={}", id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Selection test deleted successfully"));
    }
}
