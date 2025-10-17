CREATE TABLE IF NOT EXISTS users(
    id bigint not null primary key,
    fio varchar(255) not null,
    date_of_birth varchar(255) not null,
    address varchar(255) not null,
    bank_card_number varchar(255) not null,
    bar_code varchar(255) not null,
    password varchar(255) not null,
    phone_number varchar(255) not null,
    email varchar(255) not null,
    iin varchar(255) not null,
    is_male varchar(255) not null,
    is_resident varchar(255) not null,
    created_time timestamp with time zone not null,
    updated_time timestamp with time zone not null
);

CREATE TABLE IF NOT EXISTS departments(
    id bigint not null primary key,
    code varchar(255),
    name varchar(255),
    created_time timestamp with time zone not null,
    updated_time timestamp with time zone not null
);

CREATE TABLE IF NOT EXISTS teachers(
    id bigint not null primary key,
    department_id bigint not null,
    user_id bigint not null,
    salary double precision not null,
    is_full_time boolean not null,
    degree varchar(255) not null,
    studying_started_time timestamp with time zone not null
);

CREATE TABLE IF NOT EXISTS students(
    id bigint not null primary key,
    user_id bigint not null,
    group_id bigint not null,
    has_grant boolean not null,
    education_started_time timestamp with time zone not null
);

CREATE TABLE IF NOT EXISTS specialities(
    id bigint not null primary key,
    code varchar(255) not null,
    name varchar(255) not null,
    department_id bigint not null,
    created_time timestamp with time zone not null,
    updated_time timestamp with time zone not null
);

CREATE TABLE IF NOT EXISTS groups(
    id bigint not null primary key,
    speciality_id bigint not null,
    lang varchar(255) not null,
    started_time timestamp with time zone not null,
    finished_time timestamp with time zone not null,
    created_time timestamp with time zone not null,
    updated_time timestamp with time zone not null
);

CREATE TABLE IF NOT EXISTS courses(
    id bigint not null primary key,
    group_id bigint not null,
    started_time timestamp with time zone not null,
    finished_time timestamp with time zone not null,
    created_time timestamp with time zone not null,
    updated_time timestamp with time zone not null
);

CREATE TABLE IF NOT EXISTS lections(
    id bigint not null primary key,
    title varchar(255) not null,
    description varchar(255) not null,
    file BINARY LARGE OBJECT,
    created_time timestamp with time zone not null,
    updated_time timestamp with time zone not null
);

CREATE TABLE IF NOT EXISTS task(
    id BIGINT NOT NULL PRIMARY KEY,
    course_id BIGINT NOT NULL,
    type VARCHAR(255) NOT NULL,
    title VARCHAR(255) NOT NULL,
    description VARCHAR(255) NOT NULL,
    file BLOB,  -- добавлено
    started_time TIMESTAMP WITH TIME ZONE NOT NULL,
    expired_time TIMESTAMP WITH TIME ZONE NOT NULL,
    created_time TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_time TIMESTAMP WITH TIME ZONE NOT NULL
);


CREATE TABLE IF NOT EXISTS task_answer (
    id BIGINT NOT NULL PRIMARY KEY,
    task_id BIGINT NOT NULL,
    type VARCHAR(255) NOT NULL,
    title VARCHAR(255) NOT NULL,
    description VARCHAR(255) NOT NULL,
    file BLOB,  -- добавлено
    started_time TIMESTAMP WITH TIME ZONE NOT NULL,
    expired_time TIMESTAMP WITH TIME ZONE NOT NULL,
    created_time TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_time TIMESTAMP WITH TIME ZONE NOT NULL
);

