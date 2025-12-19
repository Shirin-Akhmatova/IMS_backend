INSERT INTO intern_teams (
    name,
    is_deleted,
    created_at,
    updated_at
)
VALUES (
    :name,
    FALSE,
    now(),
    now()
)
RETURNING
    id,
    name,
    is_deleted AS isDeleted,
    created_at AS createdAt,
    updated_at AS updatedAt;
