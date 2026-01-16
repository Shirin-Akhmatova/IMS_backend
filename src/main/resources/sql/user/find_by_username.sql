SELECT
    u.id AS u_id,
    u.first_name,
    u.last_name,
    u.username,
    u.password,
    u.is_active,
    u.is_deleted,
    u.created_at AS u_created_at,
    u.updated_at AS u_updated_at,
    r.id AS r_id,
    r.name AS r_name,
    r.is_deleted AS r_is_deleted,
    r.created_at AS r_created_at,
    r.updated_at AS r_updated_at
FROM users u
LEFT JOIN roles r ON u.role_id = r.id
WHERE u.username = :username AND u.is_deleted = false;