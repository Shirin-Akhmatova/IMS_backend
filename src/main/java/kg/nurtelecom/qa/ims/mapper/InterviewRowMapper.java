package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.model.AppointmentInterview;
import kg.nurtelecom.qa.ims.model.Candidate;
import kg.nurtelecom.qa.ims.model.Department;
import kg.nurtelecom.qa.ims.model.Interview;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class InterviewRowMapper implements RowMapper<Interview> {

    @Override
    public Interview mapRow(ResultSet resultSet, int rowNum) throws SQLException {
        Interview interview = new Interview();

        interview.setId(resultSet.getObject("i_id", UUID.class));
        interview.setNote(resultSet.getString("note"));
        interview.setCame(resultSet.getBoolean("came"));
        interview.setInterviewScore(resultSet.getInt("interview_score"));
        interview.setDeleted(resultSet.getBoolean("i_is_deleted"));
        interview.setCreatedAt(resultSet.getTimestamp("i_created_at").toLocalDateTime());
        interview.setUpdatedAt(resultSet.getTimestamp("i_updated_at").toLocalDateTime());

        UUID candidateId = resultSet.getObject("c_id", UUID.class);
        if(candidateId != null) {
            Candidate candidate = new Candidate();
            candidate.setId(candidateId);
            candidate.setSurname(resultSet.getString("surname"));
            candidate.setName(resultSet.getString("c_name"));
            candidate.setPatronymic(resultSet.getString("patronymic"));
            candidate.setAge(resultSet.getInt("age"));
            candidate.setPhoneNumber(resultSet.getString("phone_number"));
            candidate.setLoginTelegram(resultSet.getString("login_telegram"));
            candidate.setEmail(resultSet.getString("email"));
            candidate.setCity(resultSet.getString("city"));
            candidate.setCitizenship(resultSet.getString("citizenship"));
            candidate.setStudent(resultSet.getBoolean("is_student"));
            candidate.setUniversity(resultSet.getString("university"));
            candidate.setSpecialization(resultSet.getString("specialization"));
            candidate.setItExperience(resultSet.getString("it_experience"));
            candidate.setPlaceOfWork(resultSet.getString("place_of_work"));
            candidate.setInternInformation(resultSet.getString("intern_information"));
            candidate.setReasonOfChoice(resultSet.getString("reason_of_choice"));
            candidate.setFindOutAbout(resultSet.getString("find_out_about"));
            candidate.setKnowledgeOfLanguages(resultSet.getString("knowledge_of_languages"));
            candidate.setGithubUrl(resultSet.getString("github_url"));
            candidate.setItExpDepartment(resultSet.getString("it_exp_department"));
            candidate.setCreatedAt(resultSet.getTimestamp("c_created_at").toLocalDateTime());
            candidate.setUpdatedAt(resultSet.getTimestamp("c_updated_at").toLocalDateTime());

            UUID departmentId = resultSet.getObject("d_id", UUID.class);
            if (departmentId != null) {
                Department department = new Department();
                department.setId(departmentId);
                department.setDepartmentTitle(resultSet.getString("d_title"));
                department.setCreatedAt(resultSet.getTimestamp("d_created_at").toLocalDateTime());
                department.setUpdatedAt(resultSet.getTimestamp("d_updated_at").toLocalDateTime());
                candidate.setDepartment(department);
            }
            interview.setCandidate(candidate);
        }

        UUID appointmentId = resultSet.getObject("ai_id", UUID.class);
        if(appointmentId != null) {
            AppointmentInterview appointmentInterview = new AppointmentInterview();
            appointmentInterview.setId(appointmentId);
            appointmentInterview.setDeleted(resultSet.getBoolean("ai_is_deleted"));
            appointmentInterview.setCreatedAt(resultSet.getTimestamp("ai_created_at").toLocalDateTime());
            appointmentInterview.setUpdatedAt(resultSet.getTimestamp("ai_updated_at").toLocalDateTime());
            appointmentInterview.setCandidateId(resultSet.getObject("ai_candidate_id", UUID.class));
            appointmentInterview.setNumberId(resultSet.getObject("ai_number_id", UUID.class));

            interview.setAppointmentInterview(appointmentInterview);
        }

        return interview;
    }
}
