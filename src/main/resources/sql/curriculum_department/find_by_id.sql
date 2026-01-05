SELECT
    id,
    cd_name,
    is_deleted,
    created_at,
    updated_at
FROM curriculum_department
WHERE id = :id
  AND is_deleted = FALSE;