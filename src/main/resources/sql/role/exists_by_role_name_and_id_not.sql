SELECT COUNT(*) FROM roles
WHERE name = :role_name
AND id != :exclude_id
AND is_deleted = false