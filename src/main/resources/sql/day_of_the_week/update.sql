UPDATE day_of_the_week
SET day_week_name = :dayWeekName,
    updated_at = NOW()
WHERE id = :id
    RETURNING
    id,
    day_week_name,
    is_deleted AS deleted,
    created_at,
    updated_at;
