UPDATE curriculum
SET date = :date,
    note = :note,
    type_of_lesson_id = :type_of_lesson_id,
    day_of_the_week_id = :day_of_the_week_id,
    department_id = :department_id,
    lessons_topic_id = :lessons_topic_id,
    teacher_id = :teacher_id,
    updated_at = NOW(),
    is_deleted = :is_deleted
WHERE id = :id
AND is_deleted = FALSE;