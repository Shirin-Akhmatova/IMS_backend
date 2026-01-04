UPDATE call_statuses
SET name = :name,
    is_deleted = :isDeleted,
    updated_at = :updatedAt
WHERE id = :id
  AND is_deleted = FALSE;