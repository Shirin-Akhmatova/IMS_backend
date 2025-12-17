UPDATE topics
SET
    topic_name = :name,
    updated_at = NOW()
WHERE id = :id
    RETURNING
    id,
    topic_name AS name,
    is_deleted AS deleted,
    created_at,
    updated_at;
