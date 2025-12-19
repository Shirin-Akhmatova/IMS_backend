INSERT INTO intern_team_history (
    intern_id,
    team_id,
    start_time,
    is_deleted,
    created_at,
    updated_at
)
VALUES (
    :internId,
    :teamId,
    now(),
    FALSE,
    now(),
    now()
);
