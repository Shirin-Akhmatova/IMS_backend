SELECT
    id,
    topic_name AS name,
    is_deleted AS deleted,
    created_at,
    updated_at
FROM topics
WHERE id = :id
  AND is_deleted = FALSE;
