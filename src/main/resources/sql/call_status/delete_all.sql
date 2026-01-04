UPDATE call_statuses
SET is_deleted = TRUE,
    updated_at = now();