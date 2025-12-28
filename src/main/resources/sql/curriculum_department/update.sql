UPDATE curriculum_department
SET cd_name = :cdName,
    updated_at = :updatedAt
WHERE id = :id
  AND is_deleted = FALSE;