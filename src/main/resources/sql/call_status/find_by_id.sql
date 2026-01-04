SELECT
    id,
    name,
    is_deleted,
    created_at,
    updated_at
FROM call_statuses
WHERE id = :id
  AND is_deleted = FALSE;