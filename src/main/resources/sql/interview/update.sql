UPDATE interviews
SET note = :note,
    came = :came,
    interview_score = :interview_score,
    updated_at = :updated_at
WHERE id = :id AND is_deleted = false;