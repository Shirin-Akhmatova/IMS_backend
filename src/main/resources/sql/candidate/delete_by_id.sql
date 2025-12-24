UPDATE candidates
SET is_deleted = TRUE,
    updated_at = NOW()
WHERE id = :id;