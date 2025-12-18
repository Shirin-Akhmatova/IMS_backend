SELECT
    id,
    first_name,
    last_name,
    username,
    password,
    is_active,
    is_deleted,
    created_at,
    updated_at,
    role_id
FROM users
WHERE is_deleted = false
ORDER BY created_at DESC