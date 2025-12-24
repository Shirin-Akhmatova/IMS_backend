SELECT id, start_time, end_time, is_deleted,
       created_at, updated_at, intern_id, intern_role_id
FROM intern_role_history
WHERE intern_id = :internId
  AND end_time IS NULL
  AND is_deleted = false
    LIMIT 1;