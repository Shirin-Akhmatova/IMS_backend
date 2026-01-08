package kg.nurtelecom.qa.ims.dto.request;

import jakarta.validation.constraints.*;

import java.util.UUID;

public record CandidateRequestDto(
        @NotBlank
        @Size(min=1, max = 100)
        String surname,

        @NotBlank
        @Size(min=1, max = 100)
        String name,

        @Size(min=1, max = 100)
        String patronymic,

        @NotNull
        @Min(1)
        @Max(120)
        Integer age,

        @Size(max = 20)
        String phoneNumber,

        @Size(max = 30)
        String loginTelegram,

        @Size(max = 255)
        @Email
        String email,

        @Size(max = 30)
        String city,

        @Size(max = 100)
        String citizenship,

        @NotNull
        Boolean isStudent,

        @Size(max = 255)
        String university,

        @Size(max = 100)
        String specialization,

        String itExperience,

        String placeOfWork,

        String internInformation,

        String reasonOfChoice,

        @Size(max = 100)
        String findOutAbout,

        @Size(max = 100)
        String knowledgeOfLanguages,

        @Size(max = 255)
        String githubUrl,

        String itExpDepartment,

        @NotNull
        UUID departmentId
) {}