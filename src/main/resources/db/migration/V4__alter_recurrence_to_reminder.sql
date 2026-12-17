CREATE TABLE reminder_new (
    id integer,
    title varchar(255) not null,
    message varchar(255) not null,
    next_execution timestamp not null,
    recurrence varchar(20) not null check ((recurrence in ('NONE','DAILY','WEEKLY','MONTHLY','CUSTOM'))),
    owner_discord_id varchar(100) not null,
    active boolean not null,
    last_update timestamp not null,
    number_time integer,
    option_time varchar(20) check ((option_time in ('DAY','WEEK','MONTH'))),
    primary key (id)
);

INSERT INTO reminder_new (
    id,
    title,
    message,
    next_execution,
    recurrence,
    owner_discord_id,
    active,
    last_update,
    number_time,
    option_time
)
SELECT
    id,
    title,
    message,
    next_execution,
    recurrence,
    owner_discord_id,
    active,
    last_update,
    number_time,
    option_time
FROM reminder;

DROP TABLE reminder;

ALTER TABLE reminder_new RENAME TO reminder;

CREATE UNIQUE INDEX uk_owner_title
    ON reminder (owner_discord_id, title);