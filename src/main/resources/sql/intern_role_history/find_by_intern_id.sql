SELECT id, start_time, end_time, is_deleted,
       created_at, updated_at, intern_id, intern_role_id
FROM intern_role_history
WHERE intern_id = :internId AND is_deleted = false
ORDER BY start_time DESC;