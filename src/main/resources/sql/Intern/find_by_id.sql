SELECT
    id,
    excluded,
    current_score     AS currentScore,
    black_list        AS blackList,
    is_deleted        AS isDeleted,
    created_at        AS createdAt,
    updated_at        AS updatedAt,
    candidate_id      AS candidateId,
    current_team_id   AS currentTeamId,
    role_in_team_id   AS roleInTeamId,
    department_id     AS departmentId
FROM interns
WHERE id = :id
  AND is_deleted = FALSE;
    