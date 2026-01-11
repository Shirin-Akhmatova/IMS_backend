package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.model.*;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class MakingPhoneCallRowMapper implements RowMapper<MakingPhoneCall> {

    @Override
    public MakingPhoneCall mapRow(ResultSet rs,int rowNum) throws SQLException {
        MakingPhoneCall mPC = new MakingPhoneCall();
        mPC.setId(rs.getObject("mpc_id", UUID.class));
        mPC.setCallCount(rs.getInt("call_count"));
        mPC.setNote(rs.getString("note"));
        mPC.setCreatedAt(rs.getTimestamp("mpc_created_at").toLocalDateTime());
        mPC.setUpdatedAt(rs.getTimestamp("mpc_updated_at").toLocalDateTime());

        UUID candidateId = rs.getObject("c_id", UUID.class);
        if (candidateId != null) {
            Candidate candidate = new Candidate();
            candidate.setId(candidateId);
            candidate.setSurname(rs.getString("surname"));
            candidate.setName(rs.getString("c_name"));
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
                Department d = new Department();
                d.setId(departmentId);
                d.setDepartmentTitle(rs.getString("d_title"));
                d.setCreatedAt(rs.getTimestamp("d_created_at").toLocalDateTime());
                d.setUpdatedAt(rs.getTimestamp("d_updated_at").toLocalDateTime());
                candidate.setDepartment(d);
            }
            mPC.setCandidate(candidate);

        }

        UUID selectionTestId = rs.getObject("st_id", UUID.class);
        if (selectionTestId != null) {
            SelectionTest st = new SelectionTest();
            st.setId(selectionTestId);
            st.setStartTest(rs.getTimestamp("start_test").toLocalDateTime());
            st.setEndTest(rs.getTimestamp("end_test").toLocalDateTime());
            st.setDurationTest(rs.getString("duration_test"));
            st.setScores(rs.getBigDecimal("scores"));
            st.setPassedTest(rs.getBoolean("passed_test"));
            st.setCreatedAt(rs.getTimestamp("st_created_at").toLocalDateTime());
            st.setUpdatedAt(rs.getTimestamp("st_updated_at").toLocalDateTime());
            mPC.setSelectionTest(st);
        }

        UUID callStatusId = rs.getObject("cs_id", UUID.class);
        if (callStatusId != null) {
            CallStatus cs = new CallStatus();
            cs.setId(callStatusId);
            cs.setName(rs.getString("cs_name"));
            cs.setCreatedAt(rs.getTimestamp("cs_created_at").toLocalDateTime());
            cs.setUpdatedAt(rs.getTimestamp("cs_updated_at").toLocalDateTime());
            mPC.setCallStatus(cs);
        }




        return mPC;
    }
}
