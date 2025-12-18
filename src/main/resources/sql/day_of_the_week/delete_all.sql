UPDATE day_of_the_week
SET is_deleted = TRUE,
    updated_at = NOW()
WHERE is_deleted = FALSE;
