package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.mapper.InterviewRowMapper;
import kg.nurtelecom.qa.ims.model.Interview;
import kg.nurtelecom.qa.ims.repository.InterviewDao;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class InterviewDaoImpl implements InterviewDao {

    private final JdbcClient jdbcClient;
    private final SqlLoader sqlLoader;

    public InterviewDaoImpl(JdbcClient jdbcClient, SqlLoader sqlLoader){
        this.jdbcClient = jdbcClient;
        this.sqlLoader = sqlLoader;
    }

    @Override
    public List<Interview> findAll() {
        String sql = sqlLoader.load("sql/interview/find_all.sql");

        return jdbcClient.sql(sql)
                .query(new InterviewRowMapper())
                .list();
    }


    @Override
    public Optional<Interview> findById(UUID id) {
        String sql = sqlLoader.load("sql/interview/find_by_id.sql");

        return jdbcClient.sql(sql)
                .param("id", id)
                .query(new InterviewRowMapper())
                .optional();
    }


    @Override
    public List<Interview> findByCandidateId(UUID candidateId) {
        String sql = sqlLoader.load("sql/interview/find_by_candidate_id.sql");

        return jdbcClient.sql(sql)
                .param("candidateId", candidateId)
                .query(new InterviewRowMapper())
                .list();
    }

    @Override
    public List<Interview> findByAppointmentInterviewId(UUID appointmentInterviewId) {
        String sql = sqlLoader.load("sql/interview/find_by_appointment_id.sql");

        return jdbcClient.sql(sql)
                .param("appointmentId", appointmentInterviewId)
                .query(new InterviewRowMapper())
                .list();
    }

    @Override
    public Interview save(Interview interview) {
        String sql = sqlLoader.load("sql/interview/save.sql");

        LocalDateTime now = LocalDateTime.now();
        UUID id = UUID.randomUUID();

        jdbcClient.sql(sql)
                .param("id", id)
                .param("note", interview.getNote())
                .param("came", interview.getCame())
                .param("score", interview.getInterviewScore())
                .param("isDeleted", false)
                .param("createdAt", now)
                .param("updatedAt", now)
                .param("candidateId", interview.getCandidate().getId())
                .param("appointmentId", interview.getAppointmentInterview().getId())
                .update();


        interview.setId(id);
        interview.setCreatedAt(now);
        interview.setUpdatedAt(now);
        interview.setDeleted(false);

        return interview;
    }


    @Override
    public Interview update(Interview interview) {
        String sql = sqlLoader.load("sql/interview/update.sql");

        LocalDateTime now = LocalDateTime.now();

        int rowsAffected = jdbcClient.sql(sql)
                .param("note", interview.getNote())
                .param("came", interview.getCame())
                .param("score", interview.getInterviewScore())
                .param("updatedAt", now)
                .param("id", interview.getId())
                .update();

        if (rowsAffected == 0) {
            throw new RuntimeException("Interview not found or already deleted: " + interview.getId());
        }

        interview.setUpdatedAt(now);
        return interview;
    }

    @Override
    public void deleteById(UUID id) {
        String sql = sqlLoader.load("sql/interview/soft_by_id.sql");
        LocalDateTime now = LocalDateTime.now();

        int rowsAffected = jdbcClient.sql(sql)
                .param("updated_at", now)
                .param("id", id)
                .update();

        if (rowsAffected == 0) {
            throw new RuntimeException("Interview not found or already deleted: " + id);
}
    }
}
