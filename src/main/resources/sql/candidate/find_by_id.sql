SELECT
    c.id                    AS c_id,
    c.surname,
    c.name,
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

    d.id                    AS d_id,
    d.department_title,
    d.created_at            AS d_created_at,
    d.updated_at            AS d_updated_at
FROM candidates c
         LEFT JOIN departments d ON d.id = c.department_id
WHERE c.id = :id
  AND c.is_deleted = FALSE;
