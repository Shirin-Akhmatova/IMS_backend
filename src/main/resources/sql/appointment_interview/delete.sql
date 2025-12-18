UPDATE appointment_interviews
SET is_deleted = TRUE, updated_at = now()
WHERE id = ?;