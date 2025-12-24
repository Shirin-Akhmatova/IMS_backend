SELECT
    id,
    cd_name,
    is_deleted,
    created_at,
    updated_at
FROM curriculum_department
WHERE is_deleted = FALSE;