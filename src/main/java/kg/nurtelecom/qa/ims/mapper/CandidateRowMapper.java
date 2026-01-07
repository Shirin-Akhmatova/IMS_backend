package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.model.Candidate;
import kg.nurtelecom.qa.ims.model.Department;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class CandidateRowMapper implements RowMapper<Candidate> {

    @Override
    public Candidate mapRow(ResultSet rs, int rowNum) throws SQLException {

        Candidate candidate = new Candidate();
        candidate.setId(rs.getObject("c_id", UUID.class));
        candidate.setSurname(rs.getString("surname"));
        candidate.setName(rs.getString("name"));
        candidate.setPatronymic(rs.getString("patronymic"));
        candidate.setAge(rs.getInt("age"));
        candidate.setPhoneNumber(rs.getString("phone_number"));
        candidate.setLoginTelegram(rs.getString("login_telegram"));
        candidate.setEmail(rs.getString("email"));
        candidate.setCity(rs.getString("city"));
        candidate.setCitizenship(rs.getString("citizenship"));
        candidate.setStudent(rs.getBoolean("is_student"));
        candidate.setUniversity(rs.getString("university"));
        candidate.setSpecialization(rs.getString("specialization"));
        candidate.setItExperience(rs.getString("it_experience"));
        candidate.setPlaceOfWork(rs.getString("place_of_work"));
        candidate.setInternInformation(rs.getString("intern_information"));
        candidate.setReasonOfChoice(rs.getString("reason_of_choice"));
        candidate.setFindOutAbout(rs.getString("find_out_about"));
        candidate.setKnowledgeOfLanguages(rs.getString("knowledge_of_languages"));
        candidate.setGithubUrl(rs.getString("github_url"));
        candidate.setItExpDepartment(rs.getString("it_exp_department"));
        candidate.setCreatedAt(rs.getTimestamp("c_created_at").toLocalDateTime());
        candidate.setUpdatedAt(rs.getTimestamp("c_updated_at").toLocalDateTime());

        UUID departmentId = rs.getObject("d_id", UUID.class);
        if (departmentId != null) {
            Department department = new Department();
            department.setId(departmentId);
            department.setDepartmentTitle(rs.getString("department_title"));
            department.setCreatedAt(rs.getTimestamp("d_created_at").toLocalDateTime());
            department.setUpdatedAt(rs.getTimestamp("d_updated_at").toLocalDateTime());
            candidate.setDepartment(department);
        }

        return candidate;
    }
}
