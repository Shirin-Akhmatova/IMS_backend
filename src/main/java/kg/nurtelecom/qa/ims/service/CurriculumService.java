package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.model.Curriculum;
import kg.nurtelecom.qa.ims.repository.CurriculumRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

//@Service
//@Transactional
//public class CurriculumService {
//
//    private final CurriculumRepository curriculumRepository;
//
//    public CurriculumService(CurriculumRepository curriculumRepository) {
//        this.curriculumRepository = curriculumRepository;
//    }
//
//    public List<Curriculum> findAll() {
//        return curriculumRepository.findAll();
//    }
//
//    public Optional<Curriculum> findById(Long id) {
//        return curriculumRepository.findById(id);
//    }
//
//    public Curriculum create(CurriculumDto dto) {
//        if (dto.getDate() == null) {
//            throw new IllegalArgumentException("Дата обязательна");
//        }
//        Curriculum entity = dto.toEntity();
//        return curriculumRepository.insert(entity);
//    }
//
//    public Curriculum update(Long id, CurriculumDto dto) {
//        return curriculumRepository.update(id, dto.toEntity());
//    }
//
//    public void delete(Long id) {
//        curriculumRepository.softDelete(id);
//    }
//
//    public List<Curriculum> findByDepartmentId(Long departmentId) {
//        String sql = """
//            SELECT id,
//                   date,
//                   note,
//                   is_deleted   AS deleted,
//                   created_at   AS createdAt,
//                   updated_at   AS updatedAt,
//                   type_of_lesson_id AS typeOfLessonId,
//                   day_of_the_week_id AS dayOfTheWeekId,
//                   department_id AS departmentId,
//                   lessons_topic_id AS lessonsTopicId,
//                   teacher_id AS teacherId
//            FROM curriculum
//            WHERE department_id = :departmentId AND is_deleted = FALSE
//            ORDER BY date ASC
//            """;
//
//        return curriculumRepository.findBySql(sql, departmentId);
//    }
//}