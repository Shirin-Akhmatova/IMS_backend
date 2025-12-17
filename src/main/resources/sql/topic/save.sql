INSERT INTO topics (
    id,
    topic_name,
    is_deleted,
    created_at,
    updated_at
)
VALUES (
           gen_random_uuid(),
           :name,
           :deleted,
           NOW(),
           NOW()
       )
    RETURNING
    id,
    topic_name AS name,
    is_deleted AS deleted,
    created_at,
    updated_at;
