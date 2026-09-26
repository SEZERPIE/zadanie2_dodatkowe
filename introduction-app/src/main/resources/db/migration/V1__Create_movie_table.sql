create table movie (
    created datetime(6) not null,
    deleted datetime(6),
    modified datetime(6) not null,
    id binary(16) not null,
    release_year varchar(255),
    title varchar(255),
    primary key (id)
) engine=InnoDB;