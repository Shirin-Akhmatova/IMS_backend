INSERT INTO users (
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
) VALUES (
    :id,
    :first_name,
    :last_name,
    :username,
    :password,
    :active,
    false,
    NOW(),
    NOW(),
    :role_id
)