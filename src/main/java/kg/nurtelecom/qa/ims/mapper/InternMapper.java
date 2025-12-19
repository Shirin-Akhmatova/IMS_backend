package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.response.InternResponseDto;
import kg.nurtelecom.qa.ims.model.Intern;

import java.util.ArrayList;
import java.util.List;

public class InternMapper {

    public static InternResponseDto toDto(Intern intern) {
        return new InternResponseDto(
                intern.getId(),
                intern.isExcluded(),
                intern.isBlackList(),
                intern.getCurrentScore(),
                intern.getCreatedAt(),
                intern.getUpdatedAt(),
                intern.getCandidateId(),
                intern.getCurrentTeamId(),
                intern.getRoleInTeamId(),
                intern.getDepartmentId()
        );
    }

    public static List<InternResponseDto> toDtoList(List<Intern> interns) {
        List<InternResponseDto> list = new ArrayList<>();
        for (Intern intern : interns) {
            list.add(toDto(intern));
        }
        return list;
    }
}
