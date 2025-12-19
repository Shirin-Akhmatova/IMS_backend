UPDATE interns
SET current_team_id = :teamId,
    updated_at = now()
WHERE id = :internId
  AND is_deleted = FALSE;
