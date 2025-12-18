package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.model.CandidateNumber;
import kg.nurtelecom.qa.ims.repository.CandidateNumberDao;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class CandidateNumberDaoImpl implements CandidateNumberDao {

    private final JdbcTemplate jdbcTemplate;
    private final SqlLoader sqlLoader;

    public CandidateNumberDaoImpl(JdbcTemplate jdbcTemplate, SqlLoader sqlLoader) {
        this.jdbcTemplate = jdbcTemplate;
        this.sqlLoader = sqlLoader;
    }

    private final RowMapper<CandidateNumber> rowMapper = (rs, rowNum) -> {
        CandidateNumber cn = new CandidateNumber();
        cn.setId(rs.getObject("id", UUID.class));
        cn.setNumber(rs.getInt("number"));
        cn.setDateTime(rs.getTimestamp("date_time") != null ? rs.getTimestamp("date_time").toLocalDateTime() : null);
        cn.setDeleted(rs.getBoolean("is_deleted"));
        cn.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        cn.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        return cn;
    };

    @Override
    public List<CandidateNumber> findAll() {
        String sql = sqlLoader.load("sql/candidate_number/find_all.sql");
        return jdbcTemplate.query(sql, rowMapper);
    }

    @Override
    public Optional<CandidateNumber> findById(UUID id) {
        String sql = sqlLoader.load("sql/candidate_number/find_by_id.sql");
        return jdbcTemplate.query(sql, rowMapper, id).stream().findFirst();
    }

    @Override
    public CandidateNumber insert(CandidateNumber candidateNumber) {
        String sql = sqlLoader.load("sql/candidate_number/insert.sql");
        return jdbcTemplate.queryForObject(
                sql,
                rowMapper,
                candidateNumber.getNumber(),
                candidateNumber.getDateTime() != null ? Timestamp.valueOf(candidateNumber.getDateTime()) : null,
                candidateNumber.getDeleted() != null ? candidateNumber.getDeleted() : false
        );
    }

    @Override
    public CandidateNumber update(UUID id, CandidateNumber candidateNumber) {
        String sql = sqlLoader.load("sql/candidate_number/update.sql");
        return jdbcTemplate.queryForObject(
                sql,
                rowMapper,
                candidateNumber.getNumber(),
                candidateNumber.getDateTime() != null ? Timestamp.valueOf(candidateNumber.getDateTime()) : null,
                candidateNumber.getDeleted() != null ? candidateNumber.getDeleted() : false,
                id
        );
    }

    // мягкое удаление
    @Override
    public void delete(UUID id) {
        String sql = sqlLoader.load("sql/candidate_number/delete.sql");
        jdbcTemplate.update(sql, id);
    }
}