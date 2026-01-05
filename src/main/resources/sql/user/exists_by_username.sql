SELECT COUNT(*) FROM users
WHERE username = :username
AND is_deleted = false