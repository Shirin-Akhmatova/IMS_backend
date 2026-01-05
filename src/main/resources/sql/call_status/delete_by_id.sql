UPDATE call_statuses
SET is_deleted = TRUE,
    updated_at = now()
WHERE id = :id
  AND is_deleted = FALSE;