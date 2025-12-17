INSERT INTO day_of_the_week (
    id,
    day_week_name,
    is_deleted,
    created_at,
    updated_at
)
VALUES (
           gen_random_uuid(),
           :dayWeekName,
           :deleted,
           NOW(),
           NOW()
       )
    RETURNING
    id,
    day_week_name,
    is_deleted AS deleted,
    created_at,
    updated_at;
