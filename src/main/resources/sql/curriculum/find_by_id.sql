SELECT *
FROM curriculum
WHERE id = :id
  AND is_deleted = FALSE;