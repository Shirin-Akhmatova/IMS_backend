SELECT *
FROM appointment_interviews
WHERE is_deleted = FALSE
ORDER BY created_at DESC;