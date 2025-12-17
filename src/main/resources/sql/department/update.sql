UPDATE departments
SET department_title = :department_title, updated_at = :updated_at
WHERE id = :id AND is_deleted = false