SELECT
    id,
    lesson_name,
    is_deleted,
    created_at,
    updated_at
FROM type_of_lessons
WHERE id = :id
  AND is_deleted = FALSE;