UPDATE type_of_lessons
SET lesson_name = :lessonName,
    updated_at = :updatedAt
WHERE id = :id
  AND is_deleted = FALSE;