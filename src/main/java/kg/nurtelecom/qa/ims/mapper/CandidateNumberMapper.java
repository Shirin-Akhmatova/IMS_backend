package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.CandidateNumberRequestDto;
import kg.nurtelecom.qa.ims.dto.response.CandidateNumberResponseDto;
import kg.nurtelecom.qa.ims.model.CandidateNumber;

import java.util.ArrayList;
import java.util.List;

public class CandidateNumberMapper {

    public static CandidateNumber toEntity(CandidateNumberRequestDto request) {
        CandidateNumber number = new CandidateNumber();
        number.setNumber(request.number());
        number.setDateTime(request.dateTime());
        number.setDeleted(request.deleted() != null ? request.deleted() : Boolean.FALSE);
        return number;
    }

    public static CandidateNumberResponseDto toDto(CandidateNumber number) {
        return new CandidateNumberResponseDto(
                number.getId(),
                number.getNumber(),
                number.getDateTime(),
                number.getDeleted(),
                number.getCreatedAt(),
                number.getUpdatedAt()
        );
    }

    public static List<CandidateNumberResponseDto> toDtoList(List<CandidateNumber> numbers) {
        List<CandidateNumberResponseDto> dtoList = new ArrayList<>();
        for (CandidateNumber number : numbers) {
            dtoList.add(toDto(number));
        }
        return dtoList;
    }

    public static void updateEntityFromRequest(CandidateNumber current, CandidateNumberRequestDto dto) {
        if (dto.number() != null) current.setNumber(dto.number());
        if (dto.dateTime() != null) current.setDateTime(dto.dateTime());
        if (dto.deleted() != null) current.setDeleted(dto.deleted());
    }
}