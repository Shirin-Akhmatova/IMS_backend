SELECT *
FROM candidate_numbers
WHERE is_deleted = FALSE
ORDER BY created_at DESC;