INSERT INTO roles (
    id,
    name,
    is_deleted,
    created_at,
    updated_at
) VALUES (
    :id,
    :name,
    false,
    NOW(),
    NOW()
)