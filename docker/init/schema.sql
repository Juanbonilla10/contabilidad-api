-- -----------------------------
-- ENUMS
-- -----------------------------
CREATE TYPE card_type AS ENUM ('CREDIT', 'DEBIT', 'CASH');
CREATE TYPE transaction_type AS ENUM ('INCOME', 'EXPENSE');

-- -----------------------------
-- TABLE: users
-- -----------------------------
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- -----------------------------
-- TABLE: cards
-- -----------------------------
CREATE TABLE cards (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    name VARCHAR(255) NOT NULL,
    type card_type NOT NULL,
    bank VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- -----------------------------
-- TABLE: categories
-- -----------------------------
CREATE TABLE categories (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    name VARCHAR(255) NOT NULL,
    type transaction_type NOT NULL
);

-- -----------------------------
-- TABLE: fixed_expenses
-- -----------------------------
CREATE TABLE fixed_expenses (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    category_id BIGINT NOT NULL REFERENCES categories(id) ON DELETE RESTRICT,
    card_id BIGINT NOT NULL REFERENCES cards(id) ON DELETE RESTRICT,
    name VARCHAR(255) NOT NULL,
    amount NUMERIC(12,2) NOT NULL,
    day_of_month INT NOT NULL,
    active BOOLEAN DEFAULT TRUE
);

-- -----------------------------
-- TABLE: transactions
-- -----------------------------
CREATE TABLE transactions (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    card_id BIGINT NOT NULL REFERENCES cards(id) ON DELETE RESTRICT,
    category_id BIGINT NOT NULL REFERENCES categories(id) ON DELETE RESTRICT,
    fixed_expense_id BIGINT REFERENCES fixed_expenses(id) ON DELETE SET NULL,
    type transaction_type NOT NULL,
    amount NUMERIC(12,2) NOT NULL,
    date DATE NOT NULL,
    description VARCHAR(500),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
