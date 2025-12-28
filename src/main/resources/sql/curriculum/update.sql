UPDATE curriculum
SET date               = :date,
    note               = :note,
    type_of_lesson_id  = :typeOfLessonId,
    day_of_the_week_id = :dayOfTheWeekId,
    department_id      = :departmentId,
    lessons_topic_id   = :lessonsTopicId,
    teacher_id         = :teacherId,
    updated_at         = :updatedAt
WHERE id = :id
  AND is_deleted = FALSE;