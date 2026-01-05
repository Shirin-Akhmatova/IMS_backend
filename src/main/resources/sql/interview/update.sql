UPDATE interviews
SET note = :note,
    came = :came,
    interview_score = :score,
    updated_at = :updatedAt
WHERE id = :id AND is_deleted = false;