UPDATE intern_role_history
SET start_time = :startTime,
    end_time = :endTime,
    updated_at = :updatedAt
WHERE id = :id AND is_deleted = false;