package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.model.Curriculum;
import kg.nurtelecom.qa.ims.repository.CurriculumRepository;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class CurriculumRepositoryImpl implements CurriculumRepository {

    private final JdbcClient jdbcClient;

    public CurriculumRepositoryImpl(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    private static final String BASE_SELECT = """
            SELECT id,
                   date,
                   note,
                   is_deleted   AS deleted,
                   created_at   AS createdAt,
                   updated_at   AS updatedAt,
                   type_of_lesson_id AS typeOfLessonId,
                   day_of_the_week_id AS dayOfTheWeekId,
                   department_id AS departmentId,
                   lessons_topic_id AS lessonsTopicId,
                   teacher_id AS teacherId
            FROM curriculum
            WHERE is_deleted = FALSE
            """;

    @Override
    public List<Curriculum> findAll() {
        return jdbcClient.sql(BASE_SELECT).query(Curriculum.class).list();
    }

    @Override
    public Optional<Curriculum> findById(Long id) {
        String sql = BASE_SELECT + " AND id = :id";
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(Curriculum.class)
                .optional();
    }

    @Override
    public Curriculum insert(Curriculum curriculum) {
        String sql = """
                INSERT INTO curriculum (
                    date, note, is_deleted,
                    type_of_lesson_id, day_of_the_week_id,
                    department_id, lessons_topic_id, teacher_id
                )
                VALUES (
                    :date, :note, COALESCE(:deleted, FALSE),
                    :typeOfLessonId, :dayOfTheWeekId,
                    :departmentId, :lessonsTopicId, :teacherId
                )
                RETURNING id,
                          date,
                          note,
                          is_deleted AS deleted,
                          created_at AS createdAt,
                          updated_at AS updatedAt,
                          type_of_lesson_id AS typeOfLessonId,
                          day_of_the_week_id AS dayOfTheWeekId,
                          department_id AS departmentId,
                          lessons_topic_id AS lessonsTopicId,
                          teacher_id AS teacherId
                """;

        return jdbcClient.sql(sql)
                .param("date", curriculum.getDate())
                .param("note", curriculum.getNote())
                .param("deleted", curriculum.getDeleted())
                .param("typeOfLessonId", curriculum.getTypeOfLessonId())
                .param("dayOfTheWeekId", curriculum.getDayOfTheWeekId())
                .param("departmentId", curriculum.getDepartmentId())
                .param("lessonsTopicId", curriculum.getLessonsTopicId())
                .param("teacherId", curriculum.getTeacherId())
                .query(Curriculum.class)
                .single();
    }

    @Override
    public Curriculum update(Long id, Curriculum curriculum) {
        String sql = """
                UPDATE curriculum
                SET date                  = :date,
                    note                  = :note,
                    is_deleted            = COALESCE(:deleted, FALSE),
                    type_of_lesson_id     = :typeOfLessonId,
                    day_of_the_week_id    = :dayOfTheWeekId,
                    department_id         = :departmentId,
                    lessons_topic_id      = :lessonsTopicId,
                    teacher_id            = :teacherId,
                    updated_at            = now()
                WHERE id = :id AND is_deleted = FALSE
                RETURNING id,
                          date,
                          note,
                          is_deleted AS deleted,
                          created_at AS createdAt,
                          updated_at AS updatedAt,
                          type_of_lesson_id AS typeOfLessonId,
                          day_of_the_week_id AS dayOfTheWeekId,
                          department_id AS departmentId,
                          lessons_topic_id AS lessonsTopicId,
                          teacher_id AS teacherId
                """;

        return jdbcClient.sql(sql)
                .param("id", id)
                .param("date", curriculum.getDate())
                .param("note", curriculum.getNote())
                .param("deleted", curriculum.getDeleted())
                .param("typeOfLessonId", curriculum.getTypeOfLessonId())
                .param("dayOfTheWeekId", curriculum.getDayOfTheWeekId())
                .param("departmentId", curriculum.getDepartmentId())
                .param("lessonsTopicId", curriculum.getLessonsTopicId())
                .param("teacherId", curriculum.getTeacherId())
                .query(Curriculum.class)
                .single();
    }

    @Override
    public void softDelete(Long id) {
        String sql = """
                UPDATE curriculum
                SET is_deleted = TRUE,
                    updated_at = now()
                WHERE id = :id
                """;
        jdbcClient.sql(sql).param("id", id).update();
    }

    @Override
    public List<Curriculum> findByDepartmentId(Long departmentId) {
        String sql = BASE_SELECT + " AND department_id = :departmentId ORDER BY date ASC";
        return jdbcClient.sql(sql)
                .param("departmentId", departmentId)
                .query(Curriculum.class)
                .list();
    }

    @Override
    public List<Curriculum> findBySql(String sql, Map<String, Object> params) {
        var query = jdbcClient.sql(sql);
        for (Map.Entry<String, Object> entry : params.entrySet()) {
            query = query.param(entry.getKey(), entry.getValue());
        }
        return query.query(Curriculum.class).list();
    }
}
