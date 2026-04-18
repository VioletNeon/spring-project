create table if not exists products
(
    id             bigserial primary key,
    account_number varchar(32) unique not null,
    balance        numeric(19,2) not null default 0,
    type           varchar(20) not null,
    user_id        bigint not null,
    foreign key (user_id) references users(id) on delete cascade
);

insert into products (account_number, balance, type, user_id)
values ('3213-6456', 0.00, 'ACCOUNT', 1),
       ('3543-7576', 0.01, 'CARD', 1),
       ('9466-9865', 1000.50, 'ACCOUNT', 2),
       ('7355-8632', 42.75, 'CARD', 3),
       ('3457-6734', 789.12, 'CARD', 2);