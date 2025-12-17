SELECT
    id,
    day_week_name AS name,
    is_deleted AS deleted,
    created_at,
    updated_at
FROM day_of_the_week
WHERE id = :id
  AND is_deleted = FALSE;
