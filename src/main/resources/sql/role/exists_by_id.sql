SELECT COUNT(*) FROM roles
WHERE id = :id
AND is_deleted = false