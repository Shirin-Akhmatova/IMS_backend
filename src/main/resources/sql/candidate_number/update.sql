UPDATE candidate_numbers
SET number = ?,
    date_time = ?,
    is_deleted = ?,
    updated_at = now()
WHERE id = ?
RETURNING *;