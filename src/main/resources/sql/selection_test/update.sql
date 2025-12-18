UPDATE selection_tests
SET start_test = ?,
    end_test = ?,
    duration_test = ?::interval,
    scores = ?,
    passed_test = ?,
    is_deleted = ?,
    candidate_id = ?,
    updated_at = now()
WHERE id = ?
RETURNING *;