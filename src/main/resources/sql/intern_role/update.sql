UPDATE intern_roles
SET name = :name, updated_at = :updatedAt
WHERE id = :id AND is_deleted = false
