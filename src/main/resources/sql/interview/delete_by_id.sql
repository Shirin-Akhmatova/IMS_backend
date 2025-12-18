UPDATE interviews
SET is_deleted = true,
    updated_at = :updated_at
WHERE id = :id AND is_deleted = false;