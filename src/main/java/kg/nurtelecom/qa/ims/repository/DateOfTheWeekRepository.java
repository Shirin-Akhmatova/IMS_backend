package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.DateOfTheWeek;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class DateOfTheWeekRepository {

    private final JdbcClient jdbcClient;

    public DateOfTheWeekRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    private static final String BASE_SELECT = """
            SELECT id,
                   name,
                   is_deleted   AS deleted,
                   created_at   AS createdAt,
                   updated_at   AS updatedAt
            FROM date_of_the_week
            """;

    public List<DateOfTheWeek> findAll() {
        return jdbcClient.sql(BASE_SELECT)
                .query(DateOfTheWeek.class)
                .list();
    }

    public Optional<DateOfTheWeek> findById(Long id) {
        String sql = BASE_SELECT + " WHERE id = :id";
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(DateOfTheWeek.class)
                .optional();
    }

    public DateOfTheWeek insert(DateOfTheWeek dateOfTheWeek) {
        String sql = """
                INSERT INTO date_of_the_week (
                    name, is_deleted
                )
                VALUES (:name, COALESCE(:deleted, FALSE))
                RETURNING id,
                          name,
                          is_deleted   AS deleted,
                          created_at   AS createdAt,
                          updated_at   AS updatedAt
                """;

        return jdbcClient.sql(sql)
                .param("name", dateOfTheWeek.getName())
                .param("deleted", dateOfTheWeek.getDeleted())
                .query(DateOfTheWeek.class)
                .single();
    }

    public DateOfTheWeek update(Long id, DateOfTheWeek dateOfTheWeek) {
        String sql = """
                UPDATE date_of_the_week
                SET name       = :name,
                    is_deleted = COALESCE(:deleted, FALSE),
                    updated_at = now()
                WHERE id = :id
                RETURNING id,
                          name,
                          is_deleted   AS deleted,
                          created_at   AS createdAt,
                          updated_at   AS updatedAt
                """;

        return jdbcClient.sql(sql)
                .param("id", id)
                .param("name", dateOfTheWeek.getName())
                .param("deleted", dateOfTheWeek.getDeleted())
                .query(DateOfTheWeek.class)
                .single();
    }

    public void softDelete(Long id) {
        String sql = """
                UPDATE date_of_the_week
                SET is_deleted = TRUE,
                    updated_at = now()
                WHERE id = :id  
                """;

        jdbcClient.sql(sql)
                .param("id", id)
                .update();
    }
}