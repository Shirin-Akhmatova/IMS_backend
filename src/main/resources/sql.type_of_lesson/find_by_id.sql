SELECT *
FROM type_of_lessons
WHERE id = :id
  AND is_deleted = FALSE;