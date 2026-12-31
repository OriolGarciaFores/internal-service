create table accounts (
                          id integer,
                          user_discord_id varchar(100) not null,
                          nickname varchar(80) not null,
                          create_date timestamp not null,
                          last_update timestamp not null,
                          primary key (id)
);

CREATE UNIQUE INDEX uk_user_discord_id
    ON accounts (user_discord_id);