UPDATE intern_teams
SET is_deleted = TRUE,
    updated_at = now()
WHERE id = :id;

