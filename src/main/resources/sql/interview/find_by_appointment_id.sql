SELECT id, note, came, interview_score, is_deleted,
       created_at, updated_at, candidate_id, appointment_interview_id
FROM interviews
WHERE appointment_interview_id = :appointmentId AND is_deleted = false
ORDER BY created_at DESC;
