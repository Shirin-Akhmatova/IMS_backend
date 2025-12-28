package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.SelectionTestRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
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
    public ResponseEntity<ApiResponse<List<SelectionTestResponseDto>>> getAll() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Selection tests retrieved successfully",
                        selectionTestService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SelectionTestResponseDto>> getById(@PathVariable UUID id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Selection test found",
                        selectionTestService.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<SelectionTestResponseDto>> create(
            @Valid @RequestBody SelectionTestRequestDto dto
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("Selection test created successfully",
                        selectionTestService.create(dto)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<SelectionTestResponseDto>> update(
            @PathVariable UUID id,
            @Valid @RequestBody SelectionTestRequestDto dto
    ) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Selection test updated successfully",
                        selectionTestService.update(id, dto)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        selectionTestService.delete(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Selection test deleted successfully"));
    }
}
