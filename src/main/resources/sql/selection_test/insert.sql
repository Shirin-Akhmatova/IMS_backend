INSERT INTO selection_tests (
    start_test, end_test, duration_test, scores,
    passed_test, is_deleted, candidate_id
)
VALUES (?, ?, ?::interval, ?, ?, ?, ?)
RETURNING *;