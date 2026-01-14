SELECT
    u.id AS u_id,
    u.first_name,
    u.last_name,
    u.username,
    u.password,
    u.is_active AS active,
    u.is_deleted AS deleted,
    u.created_at AS u_created_at,
    u.updated_at AS u_updated_at,
    r.id AS role_id,
    r.name AS role_name,
    r.is_deleted AS role_deleted,
    r.created_at AS role_created_at,
    r.updated_at AS role_updated_at
FROM users u
LEFT JOIN roles r ON u.role_id = r.id
WHERE u.username = :username
  AND u.is_deleted = false;