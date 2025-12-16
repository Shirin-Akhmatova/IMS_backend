package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.repository.CandidateDao;
import kg.nurtelecom.qa.ims.model.Candidate;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class CandidateDaoImpl implements CandidateDao {

    private final JdbcClient jdbcCLient;
    private final SqlLoader sqlLoader;

    public CandidateDaoImpl(JdbcClient jdbcClient, SqlLoader sqlLoader) {
        this.jdbcCLient = jdbcClient;
        this.sqlLoader = sqlLoader;
    }

    @Override
    public List<Candidate> findAll() {
        String sql = sqlLoader.load("sql/candidate/find_all.sql");
        return jdbcCLient
                .sql(sql)
                .query(Candidate.class)
                .list();
        }

    @Override
    public Optional<Candidate> findById(UUID id) {
        return null;
    }

    @Override
    public Candidate save(Candidate candidate) {
        return null;
    }

    @Override
    public Candidate update(Candidate candidate) {
        return null;
    }

    @Override
    public void deleteAll() {
        return;
    }

    @Override
    public void deleteById(UUID id) {
        return;
    }

}
