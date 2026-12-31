CREATE TABLE gifs (
    id INTEGER,
    account_id INTEGER NOT NULL,
    title VARCHAR(80) NOT NULL,
    url VARCHAR(255) NOT NULL,
    create_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_update TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    FOREIGN KEY (account_id) REFERENCES accounts(id) ON DELETE CASCADE
);

CREATE UNIQUE INDEX uk_title ON gifs(title);
CREATE INDEX idx_gifs_account_id ON gifs(account_id);