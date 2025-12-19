SELECT
    id,
    name,
    is_deleted AS isDeleted,
    created_at AS createdAt,
    updated_at AS updatedAt
FROM intern_teams
WHERE is_deleted = FALSE;
