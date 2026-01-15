SELECT
    irh.id AS irh_id,
    irh.start_time,
    irh.end_time,
    irh.is_deleted AS irh_is_deleted,
    irh.created_at AS irh_created_at,
    irh.updated_at AS irh_updated_at,

    -- Intern fields
    i.id AS i_id,
    i.excluded,
    i.black_list,
    i.current_score,
    i.is_deleted AS i_is_deleted,
    i.created_at AS i_created_at,
    i.updated_at AS i_updated_at,
    i.candidate_id AS i_candidate_id,
    i.current_team_id AS i_current_team_id,
    i.role_in_team_id AS i_role_in_team_id,
    i.department_id AS i_department_id,

    -- InternRole fields
    ir.id AS ir_id,
    ir.role_title,
    ir.is_deleted AS ir_is_deleted,
    ir.created_at AS ir_created_at,
    ir.updated_at AS ir_updated_at

FROM intern_role_history irh
         LEFT JOIN interns i ON i.id = irh.intern_id
         LEFT JOIN intern_roles ir ON ir.id = irh.intern_role_id
WHERE irh.intern_id = :internId
  AND irh.end_time IS NULL
  AND irh.is_deleted = FALSE
    LIMIT 1;