package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.InternTeam;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class InternTeamRepository {

    private final JdbcClient jdbc;

    private static final String BASE_SELECT = """
        SELECT id,
               name,
               is_deleted AS deleted,
               created_at AS createdAt,
               updated_at AS updatedAt
        FROM intern_teams
        WHERE is_deleted = FALSE
        """;

    public InternTeamRepository(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    public List<InternTeam> findAll() {
        return jdbc.sql(BASE_SELECT)
                .query(InternTeam.class)
                .list();
    }

    public Optional<InternTeam> findById(Long id) {
        return jdbc.sql(BASE_SELECT + " AND id = :id")
                .param("id", id)
                .query(InternTeam.class)
                .optional();
    }

    public InternTeam insert(InternTeam team) {
        return jdbc.sql("""
            INSERT INTO intern_teams (name, is_deleted)
            VALUES (:name, COALESCE(:deleted, FALSE))
            RETURNING id, name, is_deleted AS deleted, created_at AS createdAt, updated_at AS updatedAt
        """)
        .param("name", team.getName())
        .param("deleted", team.getDeleted())
        .query(InternTeam.class)
        .single();
    }
}
