SELECT
    mpc.id AS mpc_id,
    mpc.call_count,
    mpc.note,
    mpc.created_at AS mpc_created_at,
    mpc.updated_at AS mpc_updated_at,

    c.id                    AS c_id,
    c.surname,
    c.name                  AS c_name,
    c.patronymic,
    c.age,
    c.phone_number,
    c.login_telegram,
    c.email,
    c.city,
    c.citizenship,
    c.is_student,
    c.university,
    c.specialization,
    c.it_experience,
    c.place_of_work,
    c.intern_information,
    c.reason_of_choice,
    c.find_out_about,
    c.knowledge_of_languages,
    c.github_url,
    c.it_exp_department,
    c.created_at            AS c_created_at,
    c.updated_at            AS c_updated_at,

    st.id AS st_id,
    st.start_test,
    st.end_test,
    st.duration_test,
    st.scores,
    st.passed_test,
    st.created_at AS st_created_at,
    st.updated_at AS st_updated_at,

    cs.id AS cs_id,
    cs.name AS cs_name,
    cs.created_at AS cs_created_at,
    cs.updated_at AS cs_updated_at,

    d.id          AS d_id,
    d.department_title AS d_title,
    d.created_at  AS d_created_at,
    d.updated_at  AS d_updated_at


FROM making_phone_calls mpc
         LEFT JOIN candidates c ON c.id = mpc.candidate_id
         LEFT JOIN selection_tests st ON st.id = mpc.selection_test_id
         LEFT JOIN call_statuses cs ON cs.id = mpc.call_status_id
         LEFT JOIN departments d ON d.id = c.department_id
WHERE mpc.id = :id
  AND mpc.is_deleted = FALSE;