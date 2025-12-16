package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.model.DateOfTheWeek;
import kg.nurtelecom.qa.ims.repository.DateOfTheWeekDao;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class DateOfTheWeekDaoImpl implements DateOfTheWeekDao {

    private final JdbcClient jdbcClient;

    public DateOfTheWeekDaoImpl(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    private static final String BASE_SELECT = """
            SELECT id,
                   day_week_name AS name,
                   is_deleted    AS deleted,
                   created_at    AS createdAt,
                   updated_at    AS updatedAt
            FROM day_of_the_week
            WHERE is_deleted = FALSE
            """;

    @Override
    public List<DateOfTheWeek> findAll() {
        return jdbcClient.sql(BASE_SELECT)
                .query(DateOfTheWeek.class)
                .list();
    }

    @Override
    public Optional<DateOfTheWeek> findById(Long id) {
        String sql = BASE_SELECT + " AND id = :id";
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(DateOfTheWeek.class)
                .optional();
    }

    @Override
    public DateOfTheWeek save(DateOfTheWeek dateOfTheWeek) {
        String sql = """
                INSERT INTO day_of_the_week (day_week_name, is_deleted, created_at, updated_at)
                VALUES (:name, COALESCE(:deleted, FALSE), now(), now())
                RETURNING id,
                          day_week_name AS name,
                          is_deleted    AS deleted,
                          created_at    AS createdAt,
                          updated_at    AS updatedAt
                """;

        return jdbcClient.sql(sql)
                .param("name", dateOfTheWeek.getName())
                .param("deleted", dateOfTheWeek.getDeleted())
                .query(DateOfTheWeek.class)
                .single();
    }

    @Override
    public DateOfTheWeek update(Long id, DateOfTheWeek dateOfTheWeek) {
        String sql = """
                UPDATE day_of_the_week
                SET day_week_name = :name,
                    updated_at    = now()
                WHERE id = :id
                RETURNING id,
                          day_week_name AS name,
                          is_deleted    AS deleted,
                          created_at    AS createdAt,
                          updated_at    AS updatedAt
                """;

        return jdbcClient.sql(sql)
                .param("id", id)
                .param("name", dateOfTheWeek.getName())
                .query(DateOfTheWeek.class)
                .single();
    }

    @Override
    public void delete(Long id) {
        String sql = """
                UPDATE day_of_the_week
                SET is_deleted = TRUE,
                    updated_at = now()
                WHERE id = :id
                """;

        jdbcClient.sql(sql)
                .param("id", id)
                .update();
    }

    @Override
    public void deleteAll() {
        String sql = """
                UPDATE day_of_the_week
                SET is_deleted = TRUE,
                    updated_at = now()
                WHERE is_deleted = FALSE
                """;

        jdbcClient.sql(sql)
                .update();
    }
}