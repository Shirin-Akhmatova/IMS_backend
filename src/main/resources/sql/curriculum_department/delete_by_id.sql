UPDATE curriculum_department
SET is_deleted = TRUE,
    updated_at = :updatedAt
WHERE id = :id