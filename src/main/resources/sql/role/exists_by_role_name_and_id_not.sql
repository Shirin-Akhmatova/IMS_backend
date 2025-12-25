SELECT COUNT(*) FROM roles
WHERE role_name = :role_name
AND id != :exclude_id
AND is_deleted = false