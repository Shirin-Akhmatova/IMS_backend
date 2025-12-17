SELECT id, department_title, is_deleted, created_at, updated_at
FROM departments
WHERE id = :id AND is_deleted = false