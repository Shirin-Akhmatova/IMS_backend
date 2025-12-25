SELECT COUNT(*) FROM roles
WHERE role_name = :role_name
AND is_deleted = false