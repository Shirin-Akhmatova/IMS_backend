UPDATE intern_role_history
SET is_deleted = true,
    updated_at = :updatedAt
WHERE id = :id AND is_deleted = false;