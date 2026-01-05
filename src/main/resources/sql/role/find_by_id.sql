SELECT
    id,
    name as role_name,
    is_deleted,
    created_at,
    updated_at
FROM roles
WHERE id = :id AND is_deleted = false