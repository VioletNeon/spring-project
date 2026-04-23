create table if not exists payments
(
    id bigserial primary key,
    product_id   bigint not null,
    user_id      bigint not null,
    amount       numeric(19,2) not null default 0,
    status       varchar(20) not null,
    created_at   timestamp not null default now(),
    updated_at   timestamp not null default now()
);
