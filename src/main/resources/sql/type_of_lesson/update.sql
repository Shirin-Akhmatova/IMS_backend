UPDATE type_of_lessons
SET lesson_name = :lesson_name,
    updated_at = NOW(),
    is_deleted = :is_deleted
WHERE id = :id
AND is_deleted = FALSE;