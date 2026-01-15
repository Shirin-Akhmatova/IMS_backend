SELECT id,
       first_name,
       last_name,
       username,
       password,
       is_active AS active,
       is_deleted AS deleted,
       created_at,
       updated_at,
       role_id
FROM users
WHERE username = :username
  AND is_deleted = false;
