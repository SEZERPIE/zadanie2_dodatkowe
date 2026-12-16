create table actor (
    created datetime(6) not null,
    deleted datetime(6),
    modified datetime(6) not null,
    id binary(16) not null,
    first_name varchar(255),
    last_name varchar(255),
    primary key (id)
) engine=InnoDB;
