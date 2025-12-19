package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.response.InternTeamResponseDto;
import kg.nurtelecom.qa.ims.model.InternTeam;

import java.util.ArrayList;
import java.util.List;

public class InternTeamMapper {

    public static InternTeamResponseDto toDto(InternTeam team) {
        return new InternTeamResponseDto(
                team.getId(),
                team.getName(),
                team.getCreatedAt(),
                team.getUpdatedAt()
        );
    }

    public static List<InternTeamResponseDto> toDtoList(List<InternTeam> teams) {
        List<InternTeamResponseDto> result = new ArrayList<>();
        for (InternTeam team : teams) {
            result.add(toDto(team));
        }
        return result;
    }
}
