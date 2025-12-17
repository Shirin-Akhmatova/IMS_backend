UPDATE lessons
SET
    lesson_name = :name,
    updated_at = NOW()
WHERE id = :id
    RETURNING
    id,
    lesson_name AS name,
    is_deleted AS deleted,
    created_at,
    updated_at;