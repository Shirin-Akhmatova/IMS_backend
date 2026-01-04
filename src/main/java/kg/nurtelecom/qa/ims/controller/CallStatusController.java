package kg.nurtelecom.qa.ims.controller;


import kg.nurtelecom.qa.ims.dto.response.CallStatusResponseDto;
import kg.nurtelecom.qa.ims.service.CallStatusService;
import kg.nurtelecom.qa.ims.service.impl.CallStatusServiceImpl;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
