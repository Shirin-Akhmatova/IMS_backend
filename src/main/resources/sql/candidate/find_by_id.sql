SELECT
    id,
    surname,
    name,
    patronymic,
    age,
    phone_number,
    login_telegram,
    email,
    city,
    citizenship,
    is_student,
    university,
    specialization,
    it_experience,
    place_of_work,
    intern_information,
    reason_of_choice,
    find_out_about,
    knowledge_of_languages,
    github_url,
    it_exp_department,
    is_deleted,
    created_at,
    updated_at,
    department_id
FROM candidates
WHERE id = :id
  AND is_deleted = FALSE;      ;
