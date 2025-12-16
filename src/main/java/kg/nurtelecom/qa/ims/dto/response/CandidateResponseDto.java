package kg.nurtelecom.qa.ims.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record CandidateResponseDto(
        UUID id,
        String surname,
        String name,
        String patronymic,
        Integer age,
        String phone_number,
        String login_telegram,
        String email,
        String city,
        String citizenship,
        boolean isStudent,
        String university,
        String specialization,
        String itExperience,
        String placeOfWork,
        String internInformation,
        String reasonOfChoice,
        String findOutAbout,
        String knowledgeOfLanguages,
        String githubUrl,
        String itExpDepartment,
        LocalDateTime createAt,
        LocalDateTime updatedAt,
        UUID departmentId
) {
}
