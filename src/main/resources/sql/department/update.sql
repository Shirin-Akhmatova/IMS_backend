UPDATE departments
SET department_title = :title, updated_at = :updatedAt
WHERE id = :id AND is_deleted = false