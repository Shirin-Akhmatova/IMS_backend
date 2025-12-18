SELECT id, department_title, is_deleted, created_at, updated_at
FROM departments
WHERE is_deleted = false
ORDER BY department_title