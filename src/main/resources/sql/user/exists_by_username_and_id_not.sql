SELECT COUNT(*) FROM users
WHERE username = :username
AND id != :exclude_id
AND is_deleted = false