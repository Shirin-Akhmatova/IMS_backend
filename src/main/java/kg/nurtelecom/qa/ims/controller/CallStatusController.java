package kg.nurtelecom.qa.ims.controller;


import kg.nurtelecom.qa.ims.dto.request.CallStatusRequestDto;
import kg.nurtelecom.qa.ims.dto.response.CallStatusResponseDto;
import kg.nurtelecom.qa.ims.service.CallStatusService;
import kg.nurtelecom.qa.ims.service.impl.CallStatusServiceImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/call-statuses")
public class CallStatusController {

    private final CallStatusService callStatusService;

    public CallStatusController(CallStatusServiceImpl callStatusServiceImpl) {
        this.callStatusService = callStatusServiceImpl;
    }

    @GetMapping
    public List<CallStatusResponseDto> getAll() {
        return callStatusService.getAll();
    }

    @GetMapping("/{id}")
    public CallStatusResponseDto getById(@PathVariable UUID id) {
        return callStatusService.getById(id);
    }

    @PostMapping
    public CallStatusResponseDto create(@RequestBody CallStatusRequestDto callStatusRequestDto) {
        return callStatusService.create(callStatusRequestDto);
    }

    @PutMapping("/{id}")
    public CallStatusResponseDto update(@PathVariable UUID id, @RequestBody CallStatusRequestDto callStatusRequestDto) {
        return callStatusService.update(id, callStatusRequestDto);
    }

    @DeleteMapping
    public void deleteAll() {
        callStatusService.deleteAll();
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable UUID id) {
        callStatusService.deleteById(id);
    }

}
