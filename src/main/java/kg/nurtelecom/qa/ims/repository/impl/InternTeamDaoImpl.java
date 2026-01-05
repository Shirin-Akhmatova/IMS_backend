package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.model.InternTeam;
import kg.nurtelecom.qa.ims.repository.InternTeamDao;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class InternTeamDaoImpl implements InternTeamDao {

    private final JdbcClient jdbc;
    private final SqlLoader sql;

    public InternTeamDaoImpl(JdbcClient jdbc, SqlLoader sql) {
        this.jdbc = jdbc;
        this.sql = sql;
    }

    @Override
    public List<InternTeam> findAll() {
        return jdbc.sql(sql.load("sql/intern_team/find_all.sql"))
                .query(InternTeam.class)
                .list();
    }

    @Override
    public Optional<InternTeam> findById(UUID id) {
        return jdbc.sql(sql.load("sql/intern_team/find_by_id.sql"))
                .param("id", id)
                .query(InternTeam.class)
                .optional();
    }

    @Override
    public InternTeam save(InternTeam team) {
        return jdbc.sql(sql.load("sql/intern_team/save.sql"))
                .param("name", team.getName())
                .query(InternTeam.class)
                .single();
    }

    @Override
    public InternTeam update(InternTeam team) {
        return jdbc.sql(sql.load("sql/intern_team/update.sql"))
                .param("id", team.getId())
                .param("name", team.getName())
                .query(InternTeam.class)
                .single();
    }

    @Override
    public boolean delete(UUID id) {
        int rows = jdbc.sql(sql.load("sql/intern_team/delete.sql"))
            .param("id", id)
            .update();

    return rows > 0;
}

}
