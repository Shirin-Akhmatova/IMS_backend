SELECT id, name, is_deleted, created_at, updated_at
FROM intern_roles
WHERE id = :id AND is_deleted = false
