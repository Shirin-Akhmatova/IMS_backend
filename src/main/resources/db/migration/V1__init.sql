CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    first_name CHAR(50) NOT NULL,
    last_name CHAR(50) NOT NULL,
    username CHAR(50) not null unique,
    password char(50) not null,
    is_active boolean default true,
    is_deleted boolean default false,
    created_at datetime default now(),
    updated_at datetime default now(),

    role_id char(50) not null,
    constraint fk_users_role
        foreign key (role_id)
        references roles(id)
        on delete set null
        on update cascade
)

create table roles (
    id BIGSERIAL PRIMARY KEY,
    name char(50) not null,
    is_deleted boolean default false,
    created_at datetime default now(),
    updated_at datetime default now(),
)

create table candidates (
    id BIGSERIAL PRIMARY KEY,
    surname char(50) not null,
    name char(50) not null,
    patronymic char(50),
    age int not null,
    phone_number char(50),
    email char(50),
    citizenship char(50),
    is_student boolean default false,
    university char(50),
    specialization char(50),
    it_experience TEXT,
    place_of_work TEXT,
    intern_information TEXT,
    reason_of_choice TEXT,
    find_out_about char(50),
    knowledge_of_languages char(50),
    github_url char(50),
    it_exp_department text,
    is_deleted boolean default false,
    created_at datetime default now(),
    updated_at datetime default now(),

    department_id BIGINT,
    constraint fk_candidates_department
        foreign key (department_id)
        references departments(id)
        on delete set null
        on update cascade

)

create table departments (
    id bigserial primary key,
    is_deleted boolean default false,
    created_at datetime default now(),
    updated_at datetime default now()
)

create table selection_test (
    id bigserial primary key,
    stat_test datetime,
    end_test datetime,
    duration_test time,
    scores decimal(10,2),
    passed_test boolean default false,
    is_deleted boolean default false,
    created_at datetime default now(),
    updated_at datetime default now(),

    candidate_id bigint,
    constraint fk_selection_test_candidates
        foreign key (candidate_id)
        references candidates(id)
        on delete set null
        on update cascade
)

create table making_phone_calls (
    id bigserial primary key,
    call_count int,
    note text,
    is_deleted boolean default false,
    created_at datetime default now(),
    updated_at datetime default now(),
    candidate_id bigint,
    selection_test_id bigint,
    call_status_id bigint,

    constraint fk_making_phone_calls_candidates
        foreign key candidate_id
        references candidates(id)
        on delete set null
        on update cascade,

    constraint fk_making_phone_calls_selection_test bigint
        foreign key selection_test_id
        references selection_test(id)
        on delete set null
        on update cascade,

    constraint fk_making_phone_calls_call_status
        foreign key call_status_id
        references call_status(id)
        on delete set null
        on update cascade

)

create table call_status (
    id bigserial primary key,
    name char(50) not null,
    is_deleted boolean default false,
    created_at datetime default now(),
    updated_at datetime default now()
)

create table appointment_interview (
    id bigserial primary key,
    is_deleted boolean default false,
    created_at datetime default now(),
    updated_at datetime default now(),
    candidate_id bigint,
    number_id bigint,

    constraint fk_appointment_interview_candidates
        foreign key candidate_id
        references candidates(id)
        on delete set null
        on update cascade,

    constraint fk_appointment_interview_number
        foreign key number_id
        references candidate_number(id)
        on delete set null
        on update cascade

)


create table candidate_number (
    id bigserial primary key,
    number int not null,
    date_time datetime,
    is_deleted boolean default false,
    created_at datetime default now(),
    updated_at datetime default now(),

    constraint uq_number_date_time unique (number, date_time)
)

create table interview (
    id bigserial primary key,
    note text,
    came boolean default false,
    interview_score decimal(10,2),
    is_deleted boolean default false,
    created_at datetime default now(),
    updated_at datetime default now(),
    candidate_id bigint,
    app_interview bigint,

    constraint fk_interview_candidate
        foreign key candidate_id
        references candidates(id)
        on delete set null
        on update cascade,

    constraint fk_interview_app_interview
        foreign key app_interview
        references appointment_interview(id)
        on delete set null
        on update cascade

)

create table interns (
    id bigserial primary key,
    excluded boolean default false,
    current_score decimal(10,2),
    black_list boolean default false,
    is_deleted boolean default false,
    created_at datetime default now(),
    updated_at datetime default now(),
    candidate_id bigint,
    current_team_id bigint,
    role_in_team_id bigint,
    department_id bigint,

    constraint fk_intern_candidate
        foreign key candidate_id
        references candidates(id)
        on delete set null
        on update cascade,

    constraint fk_intern_current_team
        foreign key current_team_id
        references intern_teams(id)
        on delete set null
        on update cascade,

    constraint fk_intern_role_in_team
        foreign key role_in_team_id
        references intern_roles(id)
        on delete set null
        on update cascade,

    constraint fk_intern_department
        foreign key department_id
        references departments(id)
        on delete set null
        on update cascade

)

create table intern_teams(
    id bigserial primary key,
    name char(50) not null,
    is_deleted boolean default false,
    created_at datetime default now(),
    updated_at datetime default now()
)

create table intern_roles(
    id bigserial primary key,
    name char(50) not null,
    is_deleted boolean default false,
    created_at datetime default now(),
    updated_at datetime default now()
)

create table intern_team_history(
    id bigserial primary key,
    start_time datetime,
    end_time datetime,
    is_deleted boolean default false,
    created_at datetime default now(),
    updated_at datetime default now(),
    intern_id bigint,
    team_id bigint,

        constraint fk_intern_team_history_intern
            foreign key intern_id
            references interns(id)
            on delete set null
            on update cascade,


        constraint fk_intern_team_history_team
            foreign key team_id
            references intern_teams(id)
            on delete set null
            on update cascade

)

create table intern_role_history(
    id bigserial primary key,
    start_time datetime,
    end_time datetime,
    is_deleted boolean default false,
    created_at datetime default now(),
    updated_at datetime default now(),
    intern_id bigint,
    intern_role_id bigint,

        constraint fk_intern_role_history_intern
            foreign key intern_id
            references interns(id)
            on delete set null
            on update cascade,

        constraint fk_intern_role_history_team
            foreign key intern_role_id
            references intern_roles(id)
            on delete set null
            on update cascade
)

create table type_of_lessons(
    id bigserial primary key,
    lesson_name char(50) not null,
    is_deleted boolean default false,
    created_at datetime default now(),
    updated_at datetime default now(),
)

create table day_of_the_week(
    id bigserial primary key,
    day_week_name date not null,
    is_deleted boolean default false,
    created_at datetime default now(),
    updated_at datetime default now(),
)

create table curriculum_department(
    id bigserial primary key,
    cd_name char(50) not null,
    is_deleted boolean default false,
    created_at datetime default now(),
    updated_at datetime default now(),
)

create table topics(
    id bigserial primary key,
    topic_name char(50) not null,
    is_deleted boolean default false,
    created_at datetime default now(),
    updated_at datetime default now(),
)

create table lessons(
    id bigserial primary key,
    lesson_name char(50) not null,
    is_deleted boolean default false,
    created_at datetime default now(),
    updated_at datetime default now(),
    topic_id bigint,

        constraint fk_lessons_topic
            foreign key topic_id
            references topics(id)
            on delete set null
            on update cascade

)

create table curriculum(
   id bigserial primary key,
   date date not null,
   note TEXT,
   is_deleted boolean default false,
   created_at datetime default now(),
   updated_at datetime default now(),
   type_of_lesson_id bigint,
   day_of_the_week_id bigint,
   department_id bigint,
   lessons_topic_id bigint,
   teacher_id bigint,

       constraint fk_curriculum_type_of_lesson
           foreign key type_of_lesson_id
           references type_of_lessons(id)
           on delete set null
           on update cascade,


       constraint fk_curriculum_day_of_the_week
           foreign key day_of_the_week_id
           references day_of_the_week(id)
           on delete set null
           on update cascade,

       constraint fk_curriculum_department
           foreign key department_id
           references curriculum_department(id)
           on delete set null
           on update cascade,

       constraint fk_curriculum_lesson_topic
           foreign key lessons_topic_id
           references lessons(id)
           on delete set null
           on update cascade,


       constraint fk_curriculum_teacher
           foreign key teacher_id
           references users(id)
           on delete set null
           on update cascade
)