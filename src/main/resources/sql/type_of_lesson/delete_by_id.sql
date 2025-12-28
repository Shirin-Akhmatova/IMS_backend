UPDATE type_of_lessons
SET is_deleted = TRUE,
    updated_at = :updatedAt
WHERE id = :id
  AND is_deleted = FALSE;