SELECT
    id,
    lesson_name AS name,
    is_deleted AS deleted,
    created_at,
    updated_at
FROM lessons
WHERE id = :id
  AND is_deleted = FALSE;