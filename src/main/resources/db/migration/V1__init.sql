CREATE TABLE roles (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    is_deleted boolean DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT now(),
    updated_at TIMESTAMP DEFAULT now()
);

CREATE TABLE departments (
    id BIGSERIAL PRIMARY KEY,
    department_title VARCHAR(50) NOT NULL,
    is_deleted boolean DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT now(),
    updated_at TIMESTAMP DEFAULT now()
);

CREATE TABLE candidates (
    id BIGSERIAL PRIMARY KEY,
    surname VARCHAR(50) NOT NULL,
    name VARCHAR(50) NOT NULL,
    patronymic VARCHAR(50),
    age int NOT NULL,
    phone_number VARCHAR(50),
    email VARCHAR(50),
    citizenship VARCHAR(50),
    is_student boolean DEFAULT FALSE,
    university VARCHAR(50),
    specialization VARCHAR(50),
    it_experience TEXT,
    place_of_work TEXT,
    intern_information TEXT,
    reason_of_choice TEXT,
    find_out_about VARCHAR(50),
    knowledge_of_languages VARCHAR(50),
    github_url VARCHAR(50),
    it_exp_department text,
    is_deleted boolean DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT now(),
    updated_at TIMESTAMP DEFAULT now(),

    department_id BIGINT,
    CONSTRAINT fk_candidates_department
        FOREIGN KEY (department_id)
        REFERENCES departments(id)
        ON DELETE SET NULL
        ON UPDATE CASCADE

);

CREATE TABLE selection_test (
    id BIGSERIAL PRIMARY KEY,
    start_test TIMESTAMP,
    end_test TIMESTAMP,
    duration_test INTERVAL,
    scores decimal(10,2),
    passed_test boolean DEFAULT FALSE,
    is_deleted boolean DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT now(),
    updated_at TIMESTAMP DEFAULT now(),

    candidate_id bigint,
    CONSTRAINT fk_selection_test_candidates
        FOREIGN KEY (candidate_id)
        REFERENCES candidates(id)
        ON DELETE SET NULL
        ON UPDATE CASCADE
);

CREATE TABLE call_status (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    is_deleted boolean DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT now(),
    updated_at TIMESTAMP DEFAULT now()
);

CREATE TABLE making_phone_calls (
    id BIGSERIAL PRIMARY KEY,
    call_count int,
    note TEXT,
    is_deleted boolean DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT now(),
    updated_at TIMESTAMP DEFAULT now(),
    candidate_id bigint,
    selection_test_id bigint,
    call_status_id bigint,

    CONSTRAINT fk_making_phone_calls_candidates
        FOREIGN KEY (candidate_id)
        REFERENCES candidates(id)
        ON DELETE SET NULL
        ON UPDATE CASCADE,

    CONSTRAINT fk_making_phone_calls_selection_test
        FOREIGN KEY (selection_test_id)
        REFERENCES selection_test(id)
        ON DELETE SET NULL
        ON UPDATE CASCADE,

    CONSTRAINT fk_making_phone_calls_call_status
        FOREIGN KEY (call_status_id)
        REFERENCES call_status(id)
        ON DELETE SET NULL
        ON UPDATE CASCADE

);

CREATE TABLE candidate_number (
    id BIGSERIAL PRIMARY KEY,
    number int NOT NULL,
    date_time TIMESTAMP,
    is_deleted boolean DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT now(),
    updated_at TIMESTAMP DEFAULT now(),

    CONSTRAINT uq_number_date_time unique (number, date_time)
);

CREATE TABLE appointment_interview (
    id BIGSERIAL PRIMARY KEY,
    is_deleted boolean DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT now(),
    updated_at TIMESTAMP DEFAULT now(),
    candidate_id bigint,
    number_id bigint,

    CONSTRAINT fk_appointment_interview_candidates
        FOREIGN KEY (candidate_id)
        REFERENCES candidates(id)
        ON DELETE SET NULL
        ON UPDATE CASCADE,

    CONSTRAINT fk_appointment_interview_number
        FOREIGN KEY (number_id)
        REFERENCES candidate_number(id)
        ON DELETE SET NULL
        ON UPDATE CASCADE

);

CREATE TABLE interview (
    id BIGSERIAL PRIMARY KEY,
    note text,
    came boolean DEFAULT FALSE,
    interview_score decimal(10,2),
    is_deleted boolean DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT now(),
    updated_at TIMESTAMP DEFAULT now(),
    candidate_id bigint,
    app_interview bigint,

    CONSTRAINT fk_interview_candidate
        FOREIGN KEY (candidate_id)
        REFERENCES candidates(id)
        ON DELETE SET NULL
        ON UPDATE CASCADE,

    CONSTRAINT fk_interview_app_interview
        FOREIGN KEY (app_interview)
        REFERENCES appointment_interview(id)
        ON DELETE SET NULL
        ON UPDATE CASCADE

);

CREATE TABLE intern_teams(
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    is_deleted boolean DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT now(),
    updated_at TIMESTAMP DEFAULT now()
);

CREATE TABLE intern_roles(
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    is_deleted boolean DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT now(),
    updated_at TIMESTAMP DEFAULT now()
);

CREATE TABLE interns (
    id BIGSERIAL PRIMARY KEY,
    excluded boolean DEFAULT FALSE,
    current_score decimal(10,2),
    black_list boolean DEFAULT FALSE,
    is_deleted boolean DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT now(),
    updated_at TIMESTAMP DEFAULT now(),
    candidate_id bigint,
    current_team_id bigint,
    role_in_team_id bigint,
    department_id bigint,

    CONSTRAINT fk_intern_candidate
        FOREIGN KEY (candidate_id)
        REFERENCES candidates(id)
        ON DELETE SET NULL
        ON UPDATE CASCADE,

    CONSTRAINT fk_intern_current_team
        FOREIGN KEY (current_team_id)
        REFERENCES intern_teams(id)
        ON DELETE SET NULL
        ON UPDATE CASCADE,

    CONSTRAINT fk_intern_role_in_team
        FOREIGN KEY (role_in_team_id)
        REFERENCES intern_roles(id)
        ON DELETE SET NULL
        ON UPDATE CASCADE,

    CONSTRAINT fk_intern_department
        FOREIGN KEY (department_id)
        REFERENCES departments(id)
        ON DELETE SET NULL
        ON UPDATE CASCADE

);

CREATE TABLE intern_team_history(
    id BIGSERIAL PRIMARY KEY,
    start_time TIMESTAMP,
    end_time TIMESTAMP,
    is_deleted boolean DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT now(),
    updated_at TIMESTAMP DEFAULT now(),
    intern_id bigint,
    team_id bigint,

        CONSTRAINT fk_intern_team_history_intern
            FOREIGN KEY (intern_id)
            REFERENCES interns(id)
            ON DELETE SET NULL
            ON UPDATE CASCADE,


        CONSTRAINT fk_intern_team_history_team
            FOREIGN KEY (team_id)
            REFERENCES intern_teams(id)
            ON DELETE SET NULL
            ON UPDATE CASCADE

);

CREATE TABLE intern_role_history(
    id BIGSERIAL PRIMARY KEY,
    start_time TIMESTAMP,
    end_time TIMESTAMP,
    is_deleted boolean DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT now(),
    updated_at TIMESTAMP DEFAULT now(),
    intern_id bigint,
    intern_role_id bigint,

        CONSTRAINT fk_intern_role_history_intern
            FOREIGN KEY (intern_id)
            REFERENCES interns(id)
            ON DELETE SET NULL
            ON UPDATE CASCADE,

        CONSTRAINT fk_intern_role_history_team
            FOREIGN KEY (intern_role_id)
            REFERENCES intern_roles(id)
            ON DELETE SET NULL
            ON UPDATE CASCADE
);

CREATE TABLE type_of_lessons(
    id BIGSERIAL PRIMARY KEY,
    lesson_name VARCHAR(50) NOT NULL,
    is_deleted boolean DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT now(),
    updated_at TIMESTAMP DEFAULT now()
);

CREATE TABLE day_of_the_week(
    id BIGSERIAL PRIMARY KEY,
    day_week_name VARCHAR(20) NOT NULL,
    is_deleted boolean DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT now(),
    updated_at TIMESTAMP DEFAULT now()
);

CREATE TABLE curriculum_department(
    id BIGSERIAL PRIMARY KEY,
    cd_name VARCHAR(50) NOT NULL,
    is_deleted boolean DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT now(),
    updated_at TIMESTAMP DEFAULT now()
);

CREATE TABLE topics(
    id BIGSERIAL PRIMARY KEY,
    topic_name VARCHAR(50) NOT NULL,
    is_deleted boolean DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT now(),
    updated_at TIMESTAMP DEFAULT now()
);

CREATE TABLE lessons(
    id BIGSERIAL PRIMARY KEY,
    lesson_name VARCHAR(50) NOT NULL,
    is_deleted boolean DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT now(),
    updated_at TIMESTAMP DEFAULT now(),
    topic_id bigint,

        CONSTRAINT fk_lessons_topic
            FOREIGN KEY (topic_id)
            REFERENCES topics(id)
            ON DELETE SET NULL
            ON UPDATE CASCADE
);

CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    is_active boolean DEFAULT TRUE,
    is_deleted boolean DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW(),

    role_id BIGINT NULL,
    CONSTRAINT fk_users_role
        FOREIGN KEY (role_id)
        REFERENCES roles(id)
        ON DELETE SET NULL
        ON UPDATE CASCADE
);

CREATE TABLE curriculum(
   id BIGSERIAL PRIMARY KEY,
   date DATE NOT NULL,
   note TEXT,
   is_deleted boolean DEFAULT FALSE,
   created_at TIMESTAMP DEFAULT now(),
   updated_at TIMESTAMP DEFAULT now(),
   type_of_lesson_id bigint,
   day_of_the_week_id bigint,
   department_id bigint,
   lessons_topic_id bigint,
   teacher_id bigint,

       CONSTRAINT fk_curriculum_type_of_lesson
           FOREIGN KEY (type_of_lesson_id)
           REFERENCES type_of_lessons(id)
           ON DELETE SET NULL
           ON UPDATE CASCADE,


       CONSTRAINT fk_curriculum_day_of_the_week
           FOREIGN KEY (day_of_the_week_id)
           REFERENCES day_of_the_week(id)
           ON DELETE SET NULL
           ON UPDATE CASCADE,

       CONSTRAINT fk_curriculum_department
           FOREIGN KEY (department_id)
           REFERENCES curriculum_department(id)
           ON DELETE SET NULL
           ON UPDATE CASCADE,

       CONSTRAINT fk_curriculum_lesson_topic
           FOREIGN KEY (lessons_topic_id)
           REFERENCES lessons(id)
           ON DELETE SET NULL
           ON UPDATE CASCADE,


       CONSTRAINT fk_curriculum_teacher
           FOREIGN KEY (teacher_id)
           REFERENCES users(id)
           ON DELETE SET NULL
           ON UPDATE CASCADE
);