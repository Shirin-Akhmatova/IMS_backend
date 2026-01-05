SELECT
    id,
    name,
    is_deleted,
    created_at,
    updated_at
FROM call_statuses
WHERE is_deleted = FALSE;