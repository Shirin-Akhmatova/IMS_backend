SELECT
    id,
    topic_name AS name,
    is_deleted AS deleted,
    created_at,
    updated_at
FROM topics
WHERE is_deleted = FALSE;
