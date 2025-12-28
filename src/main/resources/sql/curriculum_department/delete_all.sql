UPDATE curriculum_department
SET is_deleted = TRUE,
    updated_at = NOW()
WHERE is_deleted = FALSE;