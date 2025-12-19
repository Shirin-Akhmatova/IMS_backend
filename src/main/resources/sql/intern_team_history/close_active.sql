UPDATE intern_team_history
SET end_time = now(),
    updated_at = now()
WHERE intern_id = :internId
  AND end_time IS NULL
  AND is_deleted = FALSE;
