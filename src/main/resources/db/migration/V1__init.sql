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
    email_char(50),

)