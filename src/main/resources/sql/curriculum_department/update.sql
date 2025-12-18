UPDATE curriculum_department
SET cd_name = :cd_name,
    updated_at = NOW(),
    is_deleted = :is_deleted
WHERE id = :id
AND is_deleted = FALSE;