SELECT COUNT(*) FROM roles
WHERE name = :role_name
AND is_deleted = false