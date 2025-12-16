package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.SelectionTestRequestDto;
import kg.nurtelecom.qa.ims.dto.response.SelectionTestResponseDto;
import kg.nurtelecom.qa.ims.model.SelectionTest;

import java.util.ArrayList;
import java.util.List;

public class SelectionTestMapper {

    public static SelectionTest toEntity(SelectionTestRequestDto request) {
        SelectionTest test = new SelectionTest();
        test.setStartTest(request.startTest());
        test.setEndTest(request.endTest());
        test.setDurationTest(request.durationTest());
        test.setScores(request.scores());
        test.setPassedTest(request.passedTest() != null ? request.passedTest() : Boolean.FALSE);
        test.setDeleted(request.deleted() != null ? request.deleted() : Boolean.FALSE);
        test.setCandidateId(request.candidateId());
        return test;
    }

    public static SelectionTestResponseDto toDto(SelectionTest test) {
        return new SelectionTestResponseDto(
                test.getId(),
                test.getStartTest(),
                test.getEndTest(),
                test.getDurationTest(),
                test.getScores(),
                test.getPassedTest(),
                test.getDeleted(),
                test.getCreatedAt(),
                test.getUpdatedAt(),
                test.getCandidateId()
        );
    }

    public static List<SelectionTestResponseDto> toDtoList(List<SelectionTest> tests) {
        List<SelectionTestResponseDto> dtoList = new ArrayList<>();
        for (SelectionTest test : tests) {
            dtoList.add(toDto(test));
        }
        return dtoList;
    }

    public static void updateEntityFromRequest(SelectionTest current, SelectionTestRequestDto dto) {
        if (dto.startTest() != null) current.setStartTest(dto.startTest());
        if (dto.endTest() != null) current.setEndTest(dto.endTest());
        if (dto.durationTest() != null) current.setDurationTest(dto.durationTest());
        if (dto.scores() != null) current.setScores(dto.scores());
        if (dto.passedTest() != null) current.setPassedTest(dto.passedTest());
        if (dto.deleted() != null) current.setDeleted(dto.deleted());
        if (dto.candidateId() != null) current.setCandidateId(dto.candidateId());
    }
}