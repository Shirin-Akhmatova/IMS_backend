SELECT
    id,
    name,
    is_deleted,
    created_at,
    updated_at
FROM roles
WHERE is_deleted = false
ORDER BY name