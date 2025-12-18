SELECT
    i.id,
    i.note,
    i.came,
    i.interview_score,
    i.is_deleted,
    i.created_at,
    i.updated_at,
    -- Candidate fields
    c.id as candidate_id,
    c.full_name as candidate_full_name,
    c.email as candidate_email,
    c.phone as candidate_phone,
    -- AppointmentInterview fields
    ai.id as appointment_interview_id
FROM interviews i
LEFT JOIN candidates c ON i.candidate_id = c.id
LEFT JOIN appointment_interviews ai ON i.appointment_interview_id = ai.id
WHERE i.appointment_interview_id = :appointmentId AND i.is_deleted = false
ORDER BY i.created_at DESC;