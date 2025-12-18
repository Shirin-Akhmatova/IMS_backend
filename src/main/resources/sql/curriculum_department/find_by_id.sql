SELECT *
FROM curriculum_department
WHERE id = :id
  AND is_deleted = FALSE;