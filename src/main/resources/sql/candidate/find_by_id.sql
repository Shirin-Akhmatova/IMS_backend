SELECT *
FROM candidates
WHERE id = :id
  AND is_deleted = FALSE;      ;
