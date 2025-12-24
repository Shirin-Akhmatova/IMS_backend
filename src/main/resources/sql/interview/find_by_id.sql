SELECT id, note, came, interview_score, is_deleted,
       created_at, updated_at, candidate_id, appointment_interview_id
FROM interviews
WHERE id = :id AND is_deleted = false;