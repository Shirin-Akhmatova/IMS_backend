INSERT INTO curriculum (
    id,
    date,
    note,
    type_of_lesson_id,
    day_of_the_week_id,
    department_id,
    lessons_topic_id,
    teacher_id,
    is_deleted,
    created_at,
    updated_at
) VALUES (
             :id,
             :date,
             :note,
             :typeOfLessonId,
             :dayOfTheWeekId,
             :departmentId,
             :lessonsTopicId,
             :teacherId,
             :isDeleted,
             :createdAt,
             :updatedAt
         );