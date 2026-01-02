CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE users (
                       id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
                       name varchar(120) NOT NULL,
                       email varchar(180) NOT NULL UNIQUE,
                       password_hash varchar(255) NOT NULL,
                       created_at timestamptz NOT NULL DEFAULT now()
);

CREATE TABLE accounts (
                          id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
                          user_id uuid NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                          name varchar(120) NOT NULL,
                          type varchar(40) NOT NULL,
                          currency char(3) NOT NULL DEFAULT 'EUR',
                          created_at timestamptz NOT NULL DEFAULT now()
);

CREATE TABLE categories (
                            id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
                            user_id uuid NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                            name varchar(120) NOT NULL,
                            type varchar(20) NOT NULL,
                            created_at timestamptz NOT NULL DEFAULT now()
);

CREATE TABLE transactions (
                              id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
                              user_id uuid NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                              account_id uuid NOT NULL REFERENCES accounts(id) ON DELETE CASCADE,
                              category_id uuid NOT NULL REFERENCES categories(id) ON DELETE CASCADE,
                              type varchar(20) NOT NULL,
                              amount numeric(14,2) NOT NULL,
                              description text,
                              occurred_at date NOT NULL,
                              created_at timestamptz NOT NULL DEFAULT now()
);

CREATE INDEX idx_transactions_user_date ON transactions(user_id, occurred_at);
CREATE INDEX idx_transactions_account ON transactions(account_id);
CREATE INDEX idx_transactions_category ON transactions(category_id);
