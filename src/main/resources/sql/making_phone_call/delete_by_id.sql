UPDATE making_phone_calls
SET is_deleted = TRUE,
    updated_at = NOW()
WHERE id = :id;