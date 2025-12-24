package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.model.AppointmentInterview;
import kg.nurtelecom.qa.ims.repository.AppointmentInterviewDao;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class AppointmentInterviewDaoImpl implements AppointmentInterviewDao {

    private final JdbcTemplate jdbcTemplate;
    private final SqlLoader sqlLoader;

    public AppointmentInterviewDaoImpl(JdbcTemplate jdbcTemplate, SqlLoader sqlLoader) {
        this.jdbcTemplate = jdbcTemplate;
        this.sqlLoader = sqlLoader;
    }

    private final RowMapper<AppointmentInterview> rowMapper = (rs, rowNum) -> {
        AppointmentInterview ai = new AppointmentInterview();

        ai.setId(rs.getObject("id", UUID.class));
        ai.setDeleted(rs.getObject("is_deleted", Boolean.class));

        var createdTs = rs.getTimestamp("created_at");
        ai.setCreatedAt(createdTs != null ? createdTs.toLocalDateTime() : null);

        var updatedTs = rs.getTimestamp("updated_at");
        ai.setUpdatedAt(updatedTs != null ? updatedTs.toLocalDateTime() : null);

        ai.setCandidateId(rs.getObject("candidate_id", UUID.class));
        ai.setNumberId(rs.getObject("number_id", UUID.class));

        return ai;
    };


    @Override
    public List<AppointmentInterview> findAll() {
        String sql = sqlLoader.load("sql/appointment_interview/find_all.sql");
        return jdbcTemplate.query(sql, rowMapper);
    }

    @Override
    public Optional<AppointmentInterview> findById(UUID id) {
        String sql = sqlLoader.load("sql/appointment_interview/find_by_id.sql");
        return jdbcTemplate.query(sql, rowMapper, id).stream().findFirst();
    }

    @Override
    public AppointmentInterview insert(AppointmentInterview appointmentInterview) {
        String sql = sqlLoader.load("sql/appointment_interview/insert.sql");
        return jdbcTemplate.queryForObject(
                sql,
                rowMapper,
                appointmentInterview.getDeleted() != null ? appointmentInterview.getDeleted() : false,
                appointmentInterview.getCandidateId(),
                appointmentInterview.getNumberId()
        );
    }

    @Override
    public AppointmentInterview update(UUID id, AppointmentInterview appointmentInterview) {
        String sql = sqlLoader.load("sql/appointment_interview/update.sql");
        return jdbcTemplate.queryForObject(
                sql,
                rowMapper,
                appointmentInterview.getDeleted() != null ? appointmentInterview.getDeleted() : false,
                appointmentInterview.getCandidateId(),
                appointmentInterview.getNumberId(),
                id
        );
    }

    @Override
    public void delete(UUID id) {
        String sql = sqlLoader.load("sql/appointment_interview/delete.sql");
        jdbcTemplate.update(sql, id);
    }
}