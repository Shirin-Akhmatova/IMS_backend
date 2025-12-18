INSERT INTO candidate_numbers (number, date_time, is_deleted)
VALUES (?, ?, ?)
RETURNING *;