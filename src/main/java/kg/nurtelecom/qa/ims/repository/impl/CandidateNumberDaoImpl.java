package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.model.CandidateNumber;
import kg.nurtelecom.qa.ims.repository.CandidateNumberDao;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class CandidateNumberDaoImpl implements CandidateNumberDao {

    private static final Logger log = LoggerFactory.getLogger(CandidateNumberDaoImpl.class);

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

        Timestamp dt = rs.getTimestamp("date_time");
        cn.setDateTime(dt != null ? dt.toLocalDateTime() : null);

        cn.setDeleted(rs.getObject("is_deleted", Boolean.class));

        Timestamp createdTs = rs.getTimestamp("created_at");
        cn.setCreatedAt(createdTs != null ? createdTs.toLocalDateTime() : null);

        Timestamp updatedTs = rs.getTimestamp("updated_at");
        cn.setUpdatedAt(updatedTs != null ? updatedTs.toLocalDateTime() : null);

        return cn;
    };

    @Override
    public List<CandidateNumber> findAll() {
        log.debug("[CandidateNumberDao] action=findAll - executing SQL");
        String sql = sqlLoader.load("sql/candidate_number/find_all.sql");
        return jdbcTemplate.query(sql, rowMapper);
    }

    @Override
    public Optional<CandidateNumber> findById(UUID id) {
        log.debug("[CandidateNumberDao] action=findById - executing SQL, id={}", id);
        String sql = sqlLoader.load("sql/candidate_number/find_by_id.sql");
        return jdbcTemplate.query(sql, rowMapper, id).stream().findFirst();
    }

    @Override
    public CandidateNumber insert(CandidateNumber candidateNumber) {
        log.debug("[CandidateNumberDao] action=insert - executing SQL, number={}, dateTime={}",
                candidateNumber.getNumber(), candidateNumber.getDateTime());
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
        log.debug("[CandidateNumberDao] action=update - executing SQL, id={}, number={}, dateTime={}",
                id, candidateNumber.getNumber(), candidateNumber.getDateTime());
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

    @Override
    public void delete(UUID id) {
        log.debug("[CandidateNumberDao] action=delete - executing SQL, id={}", id);
        String sql = sqlLoader.load("sql/candidate_number/delete.sql");
        jdbcTemplate.update(sql, id);
    }
}
