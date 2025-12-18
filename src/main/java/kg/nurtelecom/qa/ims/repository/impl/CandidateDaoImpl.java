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

        String sql = sqlLoader.load("sql/candidate/save.sql");
        jdbcCLient.sql(sql)
                .param("id", candidate.getId())
                .param("surname", candidate.getSurname())
                .param("name", candidate.getName())
                .param("patronymic", candidate.getPatronymic())
                .param("age", candidate.getAge())
                .param("phone_number", candidate.getPhoneNumber())
                .param("email", candidate.getEmail())
                .param("citizenship", candidate.getCitizenship())
                .param("is_student", candidate.isStudent())
                .param("university", candidate.getUniversity())
                .param("specialization", candidate.getSpecialization())
                .param("it_experience", candidate.getItExperience())
                .param("place_of_work", candidate.getPlaceOfWork())
                .param("intern_information", candidate.getInternInformation())
                .param("reason_of_choice", candidate.getReasonOfChoice())
                .param("find_out_about", candidate.getFindOutAbout())
                .param("knowledge_of_languages", candidate.getKnowledgeOfLanguages())
                .param("github_url", candidate.getGithubUrl())
                .param("it_exp_department", candidate.getItExpDepartment())
                .update();

        return candidate;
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
