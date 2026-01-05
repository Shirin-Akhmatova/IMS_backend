UPDATE call_statuses
SET is_deleted = TRUE,
    updated_at = NOW()
WHERE id = :id
  AND is_deleted = FALSE;