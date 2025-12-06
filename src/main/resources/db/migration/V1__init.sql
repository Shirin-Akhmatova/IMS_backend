CREATE TABLE roles (
                       id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                       name VARCHAR(100) NOT NULL,
                       is_deleted BOOLEAN DEFAULT FALSE,
                       created_at TIMESTAMP DEFAULT now(),
                       updated_at TIMESTAMP DEFAULT now()
);


CREATE TABLE departments (
                             id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                             department_title VARCHAR(100) NOT NULL,
                             is_deleted BOOLEAN DEFAULT FALSE,
                             created_at TIMESTAMP DEFAULT now(),
                             updated_at TIMESTAMP DEFAULT now()
);


CREATE TABLE candidates (
                            id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                            surname VARCHAR(100) NOT NULL,
                            name VARCHAR(100) NOT NULL,
                            patronymic VARCHAR(100),
                            age INT NOT NULL CHECK (age BETWEEN 1 AND 120),
                            phone_number VARCHAR(20),
                            email VARCHAR(255),
                            citizenship VARCHAR(100),
                            is_student BOOLEAN DEFAULT FALSE,
                            university VARCHAR(255),
                            specialization VARCHAR(100),
                            it_experience TEXT,
                            place_of_work TEXT,
                            intern_information TEXT,
                            reason_of_choice TEXT,
                            find_out_about VARCHAR(100),
                            knowledge_of_languages VARCHAR(100),
                            github_url VARCHAR(255),
                            it_exp_department TEXT,
                            is_deleted BOOLEAN DEFAULT FALSE,
                            created_at TIMESTAMP DEFAULT now(),
                            updated_at TIMESTAMP DEFAULT now(),

                            department_id BIGINT,
                            CONSTRAINT fk_candidates_department
                                FOREIGN KEY (department_id)
                                    REFERENCES departments(id)
                                    ON DELETE SET NULL
                                    ON UPDATE CASCADE
);

CREATE INDEX idx_candidates_department_id ON candidates(department_id);


CREATE TABLE selection_tests (
                                 id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                 start_test TIMESTAMP,
                                 end_test TIMESTAMP,
                                 duration_test INTERVAL,
                                 scores NUMERIC(10,2),
                                 passed_test BOOLEAN DEFAULT FALSE,
                                 is_deleted BOOLEAN DEFAULT FALSE,
                                 created_at TIMESTAMP DEFAULT now(),
                                 updated_at TIMESTAMP DEFAULT now(),

                                 candidate_id BIGINT,
                                 CONSTRAINT fk_selection_tests_candidate
                                     FOREIGN KEY (candidate_id)
                                         REFERENCES candidates(id)
                                         ON DELETE SET NULL
                                         ON UPDATE CASCADE
);

CREATE INDEX idx_selection_tests_candidate_id ON selection_tests(candidate_id);


CREATE TABLE call_statuses (
                               id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                               name VARCHAR(50) NOT NULL,
                               is_deleted BOOLEAN DEFAULT FALSE,
                               created_at TIMESTAMP DEFAULT now(),
                               updated_at TIMESTAMP DEFAULT now()
);


CREATE TABLE making_phone_calls (
                                    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                    call_count INT,
                                    note TEXT,
                                    is_deleted BOOLEAN DEFAULT FALSE,
                                    created_at TIMESTAMP DEFAULT now(),
                                    updated_at TIMESTAMP DEFAULT now(),
                                    candidate_id BIGINT,
                                    selection_test_id BIGINT,
                                    call_status_id BIGINT,

                                    CONSTRAINT fk_making_phone_calls_candidate
                                        FOREIGN KEY (candidate_id)
                                            REFERENCES candidates(id)
                                            ON DELETE SET NULL
                                            ON UPDATE CASCADE,

                                    CONSTRAINT fk_making_phone_calls_selection_test
                                        FOREIGN KEY (selection_test_id)
                                            REFERENCES selection_tests(id)
                                            ON DELETE SET NULL
                                            ON UPDATE CASCADE,

                                    CONSTRAINT fk_making_phone_calls_call_status
                                        FOREIGN KEY (call_status_id)
                                            REFERENCES call_statuses(id)
                                            ON DELETE SET NULL
                                            ON UPDATE CASCADE
);

CREATE INDEX idx_making_phone_calls_candidate_id ON making_phone_calls(candidate_id);
CREATE INDEX idx_making_phone_calls_selection_test_id ON making_phone_calls(selection_test_id);
CREATE INDEX idx_making_phone_calls_call_status_id ON making_phone_calls(call_status_id);


CREATE TABLE candidate_numbers (
                                   id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                   number INT NOT NULL,
                                   date_time TIMESTAMP,
                                   is_deleted BOOLEAN DEFAULT FALSE,
                                   created_at TIMESTAMP DEFAULT now(),
                                   updated_at TIMESTAMP DEFAULT now(),

                                   CONSTRAINT uq_candidate_numbers UNIQUE (number, date_time)
);


CREATE TABLE appointment_interviews (
                                        id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                        is_deleted BOOLEAN DEFAULT FALSE,
                                        created_at TIMESTAMP DEFAULT now(),
                                        updated_at TIMESTAMP DEFAULT now(),
                                        candidate_id BIGINT,
                                        number_id BIGINT,

                                        CONSTRAINT fk_appointment_interviews_candidate
                                            FOREIGN KEY (candidate_id)
                                                REFERENCES candidates(id)
                                                ON DELETE SET NULL
                                                ON UPDATE CASCADE,

                                        CONSTRAINT fk_appointment_interviews_number
                                            FOREIGN KEY (number_id)
                                                REFERENCES candidate_numbers(id)
                                                ON DELETE SET NULL
                                                ON UPDATE CASCADE
);

CREATE INDEX idx_appointment_interviews_candidate_id ON appointment_interviews(candidate_id);
CREATE INDEX idx_appointment_interviews_number_id ON appointment_interviews(number_id);


CREATE TABLE interviews (
                            id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                            note TEXT,
                            came BOOLEAN DEFAULT FALSE,
                            interview_score NUMERIC(10,2),
                            is_deleted BOOLEAN DEFAULT FALSE,
                            created_at TIMESTAMP DEFAULT now(),
                            updated_at TIMESTAMP DEFAULT now(),
                            candidate_id BIGINT,
                            appointment_interview_id BIGINT,

                            CONSTRAINT fk_interviews_candidate
                                FOREIGN KEY (candidate_id)
                                    REFERENCES candidates(id)
                                    ON DELETE SET NULL
                                    ON UPDATE CASCADE,

                            CONSTRAINT fk_interviews_appointment_interview
                                FOREIGN KEY (appointment_interview_id)
                                    REFERENCES appointment_interviews(id)
                                    ON DELETE SET NULL
                                    ON UPDATE CASCADE
);

CREATE INDEX idx_interviews_candidate_id ON interviews(candidate_id);
CREATE INDEX idx_interviews_appointment_interview_id ON interviews(appointment_interview_id);


CREATE TABLE intern_teams (
                              id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                              name VARCHAR(100) NOT NULL,
                              is_deleted BOOLEAN DEFAULT FALSE,
                              created_at TIMESTAMP DEFAULT now(),
                              updated_at TIMESTAMP DEFAULT now()
);


CREATE TABLE intern_roles (
                              id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                              name VARCHAR(100) NOT NULL,
                              is_deleted BOOLEAN DEFAULT FALSE,
                              created_at TIMESTAMP DEFAULT now(),
                              updated_at TIMESTAMP DEFAULT now()
);


CREATE TABLE interns (
                         id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                         excluded BOOLEAN DEFAULT FALSE,
                         current_score NUMERIC(10,2),
                         black_list BOOLEAN DEFAULT FALSE,
                         is_deleted BOOLEAN DEFAULT FALSE,
                         created_at TIMESTAMP DEFAULT now(),
                         updated_at TIMESTAMP DEFAULT now(),
                         candidate_id BIGINT,
                         current_team_id BIGINT,
                         role_in_team_id BIGINT,
                         department_id BIGINT,

                         CONSTRAINT fk_interns_candidate
                             FOREIGN KEY (candidate_id)
                                 REFERENCES candidates(id)
                                 ON DELETE SET NULL
                                 ON UPDATE CASCADE,

                         CONSTRAINT fk_interns_current_team
                             FOREIGN KEY (current_team_id)
                                 REFERENCES intern_teams(id)
                                 ON DELETE SET NULL
                                 ON UPDATE CASCADE,

                         CONSTRAINT fk_interns_role_in_team
                             FOREIGN KEY (role_in_team_id)
                                 REFERENCES intern_roles(id)
                                 ON DELETE SET NULL
                                 ON UPDATE CASCADE,

                         CONSTRAINT fk_interns_department
                             FOREIGN KEY (department_id)
                                 REFERENCES departments(id)
                                 ON DELETE SET NULL
                                 ON UPDATE CASCADE
);

CREATE INDEX idx_interns_candidate_id ON interns(candidate_id);
CREATE INDEX idx_interns_current_team_id ON interns(current_team_id);
CREATE INDEX idx_interns_role_in_team_id ON interns(role_in_team_id);
CREATE INDEX idx_interns_department_id ON interns(department_id);


CREATE TABLE intern_team_history (
                                     id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                     start_time TIMESTAMP,
                                     end_time TIMESTAMP,
                                     is_deleted BOOLEAN DEFAULT FALSE,
                                     created_at TIMESTAMP DEFAULT now(),
                                     updated_at TIMESTAMP DEFAULT now(),
                                     intern_id BIGINT,
                                     team_id BIGINT,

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

CREATE INDEX idx_intern_team_history_intern_id ON intern_team_history(intern_id);
CREATE INDEX idx_intern_team_history_team_id ON intern_team_history(team_id);


CREATE TABLE intern_role_history (
                                     id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                     start_time TIMESTAMP,
                                     end_time TIMESTAMP,
                                     is_deleted BOOLEAN DEFAULT FALSE,
                                     created_at TIMESTAMP DEFAULT now(),
                                     updated_at TIMESTAMP DEFAULT now(),
                                     intern_id BIGINT,
                                     intern_role_id BIGINT,

                                     CONSTRAINT fk_intern_role_history_intern
                                         FOREIGN KEY (intern_id)
                                             REFERENCES interns(id)
                                             ON DELETE SET NULL
                                             ON UPDATE CASCADE,

                                     CONSTRAINT fk_intern_role_history_role
                                         FOREIGN KEY (intern_role_id)
                                             REFERENCES intern_roles(id)
                                             ON DELETE SET NULL
                                             ON UPDATE CASCADE
);

CREATE INDEX idx_intern_role_history_intern_id ON intern_role_history(intern_id);
CREATE INDEX idx_intern_role_history_role_id ON intern_role_history(intern_role_id);


CREATE TABLE type_of_lessons (
                                 id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                 lesson_name VARCHAR(100) NOT NULL,
                                 is_deleted BOOLEAN DEFAULT FALSE,
                                 created_at TIMESTAMP DEFAULT now(),
                                 updated_at TIMESTAMP DEFAULT now()
);


CREATE TABLE day_of_the_week (
                                 id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                 day_week_name VARCHAR(50) NOT NULL,
                                 is_deleted BOOLEAN DEFAULT FALSE,
                                 created_at TIMESTAMP DEFAULT now(),
                                 updated_at TIMESTAMP DEFAULT now()
);


CREATE TABLE curriculum_department (
                                       id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                       cd_name VARCHAR(100) NOT NULL,
                                       is_deleted BOOLEAN DEFAULT FALSE,
                                       created_at TIMESTAMP DEFAULT now(),
                                       updated_at TIMESTAMP DEFAULT now()
);


CREATE TABLE topics (
                        id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                        topic_name VARCHAR(100) NOT NULL,
                        is_deleted BOOLEAN DEFAULT FALSE,
                        created_at TIMESTAMP DEFAULT now(),
                        updated_at TIMESTAMP DEFAULT now()
);


CREATE TABLE lessons (
                         id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                         lesson_name VARCHAR(100) NOT NULL,
                         is_deleted BOOLEAN DEFAULT FALSE,
                         created_at TIMESTAMP DEFAULT now(),
                         updated_at TIMESTAMP DEFAULT now(),
                         topic_id BIGINT,

                         CONSTRAINT fk_lessons_topic
                             FOREIGN KEY (topic_id)
                                 REFERENCES topics(id)
                                 ON DELETE SET NULL
                                 ON UPDATE CASCADE
);

CREATE INDEX idx_lessons_topic_id ON lessons(topic_id);


CREATE TABLE users (
                       id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                       first_name VARCHAR(100) NOT NULL,
                       last_name VARCHAR(100) NOT NULL,
                       username VARCHAR(100) NOT NULL UNIQUE,
                       password VARCHAR(255) NOT NULL,
                       is_active BOOLEAN DEFAULT TRUE,
                       is_deleted BOOLEAN DEFAULT FALSE,
                       created_at TIMESTAMP DEFAULT now(),
                       updated_at TIMESTAMP DEFAULT now(),
                       role_id BIGINT,

                       CONSTRAINT fk_users_role
                           FOREIGN KEY (role_id)
                               REFERENCES roles(id)
                               ON DELETE SET NULL
                               ON UPDATE CASCADE
);

CREATE INDEX idx_users_role_id ON users(role_id);


CREATE TABLE curriculum (
                            id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                            date DATE NOT NULL,
                            note TEXT,
                            is_deleted BOOLEAN DEFAULT FALSE,
                            created_at TIMESTAMP DEFAULT now(),
                            updated_at TIMESTAMP DEFAULT now(),
                            type_of_lesson_id BIGINT,
                            day_of_the_week_id BIGINT,
                            department_id BIGINT,
                            lessons_topic_id BIGINT,
                            teacher_id BIGINT,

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

CREATE INDEX idx_curriculum_type_of_lesson_id ON curriculum(type_of_lesson_id);
CREATE INDEX idx_curriculum_day_of_the_week_id ON curriculum(day_of_the_week_id);
CREATE INDEX idx_curriculum_department_id ON curriculum(department_id);
CREATE INDEX idx_curriculum_lessons_topic_id ON curriculum(lessons_topic_id);
CREATE INDEX idx_curriculum_teacher_id ON curriculum(teacher_id);
