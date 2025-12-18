INSERT INTO appointment_interviews (is_deleted, candidate_id, number_id)
VALUES (?, ?, ?)
RETURNING *;