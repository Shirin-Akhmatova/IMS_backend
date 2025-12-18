INSERT INTO interviews (id, note, came, interview_score, is_deleted,
                       created_at, updated_at, candidate_id, appointment_interview_id)
VALUES (:id, :note, :came, :score, :is_deleted,
        :created_at, :updated_at, :candidate_id, :appointment_id);