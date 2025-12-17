package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.model.DayOfTheWeek;
import kg.nurtelecom.qa.ims.repository.DayOfTheWeekDao;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class DayOfTheWeekDaoImpl implements DayOfTheWeekDao {

    private final JdbcClient jdbcClient;
    private final SqlLoader sqlLoader;

    public DayOfTheWeekDaoImpl(JdbcClient jdbcClient, SqlLoader sqlLoader) {
        this.jdbcClient = jdbcClient;
        this.sqlLoader = sqlLoader;
    }

    @Override
    public List<DayOfTheWeek> findAll() {
        String sql = sqlLoader.load("sql/day_of_the_week/find_all.sql");
        return jdbcClient
                .sql(sql)
                .query(DayOfTheWeek.class)
                .list();
    }

    @Override
    public Optional<DayOfTheWeek> findById(UUID id) {
        String sql = sqlLoader.load("sql/day_of_the_week/find_by_id.sql");
        return jdbcClient
                .sql(sql)
                .param("id", id)
                .query(DayOfTheWeek.class)
                .optional();
    }

    @Override
    public DayOfTheWeek save(DayOfTheWeek dayOfTheWeek) {
        String sql = sqlLoader.load("sql/day_of_the_week/save.sql");
        return jdbcClient
                .sql(sql)
                .param("dayWeekName", dayOfTheWeek.getDayWeekName())
                .param("deleted", dayOfTheWeek.getDeleted() != null ? dayOfTheWeek.getDeleted() : false)
                .query(DayOfTheWeek.class)
                .single();
    }

    @Override
    public DayOfTheWeek update(UUID id, DayOfTheWeek dayOfTheWeek) {
        String sql = sqlLoader.load("sql/day_of_the_week/update.sql");
        return jdbcClient
                .sql(sql)
                .param("id", id)
                .param("dayWeekName", dayOfTheWeek.getDayWeekName())
                .query(DayOfTheWeek.class)
                .single();
    }

    @Override
    public void deleteAll() {
        String sql = sqlLoader.load("sql/day_of_the_week/delete_all.sql");
        jdbcClient
                .sql(sql)
                .update();
    }

    @Override
    public void delete(UUID id) {
        String sql = sqlLoader.load("sql/day_of_the_week/delete_by_id.sql");
        jdbcClient
                .sql(sql)
                .param("id", id)
                .update();
    }
}
