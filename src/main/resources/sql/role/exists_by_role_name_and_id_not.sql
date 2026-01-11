SELECT COUNT(*) FROM roles
WHERE name = :name
AND id != :exclude_id
AND is_deleted = false