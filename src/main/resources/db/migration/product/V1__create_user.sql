create table if not exists users
(
    id bigserial primary key,
    username varchar(255) unique not null
);

insert into users (username)
values ('Алексей'),
       ('Кристина'),
       ('Владимир');