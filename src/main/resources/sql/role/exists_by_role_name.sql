SELECT COUNT(*) FROM roles
WHERE name = :name
AND is_deleted = false