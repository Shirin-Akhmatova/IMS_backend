SELECT COUNT(*) FROM users
WHERE id = :id
AND is_deleted = false