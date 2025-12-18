UPDATE selection_tests
SET is_deleted = TRUE, updated_at = now()
WHERE id = ?;