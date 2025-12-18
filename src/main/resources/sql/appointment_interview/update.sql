UPDATE appointment_interviews
SET is_deleted = ?,
    candidate_id = ?,
    number_id = ?,
    updated_at = now()
WHERE id = ?
RETURNING *;