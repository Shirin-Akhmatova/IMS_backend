UPDATE users
SET
    first_name = :first_name,
    last_name = :last_name,
    username = :username,
    password = :password,
    is_active = :active,
    role_id = :role_id,
    updated_at = NOW()
WHERE id = :id AND is_deleted = false