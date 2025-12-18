SELECT
    id,
    lesson_name AS name,
    is_deleted AS deleted,
    created_at,
    updated_at
FROM lessons
WHERE is_deleted = FALSE;