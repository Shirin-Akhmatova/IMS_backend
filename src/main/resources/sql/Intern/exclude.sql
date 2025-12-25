UPDATE intern
SET excluded = TRUE,
    updated_at = now()
WHERE id = :id
  AND excluded = FALSE
  AND is_deleted = FALSE;