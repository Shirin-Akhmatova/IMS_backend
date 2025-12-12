UPDATE candidates
SET is_deleted = TRUE
WHERE id = :id;