UPDATE candidate_numbers
SET is_deleted = TRUE, updated_at = now()
WHERE id = ?;