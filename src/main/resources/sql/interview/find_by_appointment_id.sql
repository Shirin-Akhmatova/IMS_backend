SELECT
    i.id AS i_id,
    i.note,
    i.came,
    i.interview_score,
    i.is_deleted AS i_is_deleted,
    i.created_at AS i_created_at,
    i.updated_at AS i_updated_at,

    -- Candidate fields
    c.id AS c_id,
    c.surname,
    c.name AS c_name,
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
    c.created_at AS c_created_at,
    c.updated_at AS c_updated_at,

    -- Department fields (nested in Candidate)
    d.id AS d_id,
    d.department_title AS d_title,
    d.created_at AS d_created_at,
    d.updated_at AS d_updated_at,

    -- AppointmentInterview fields
    ai.id AS ai_id,
    ai.is_deleted AS ai_is_deleted,
    ai.created_at AS ai_created_at,
    ai.updated_at AS ai_updated_at,
    ai.candidate_id AS ai_candidate_id,
    ai.number_id AS ai_number_id

FROM interviews i
         LEFT JOIN candidates c ON c.id = i.candidate_id
         LEFT JOIN departments d ON d.id = c.department_id
         LEFT JOIN appointment_interviews ai ON ai.id = i.appointment_interview_id
WHERE i.appointment_interview_id = :appointmentId
  AND i.is_deleted = FALSE
ORDER BY i.created_at DESC;