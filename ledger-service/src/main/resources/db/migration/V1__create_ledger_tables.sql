CREATE TABLE journals (

                          id BIGSERIAL PRIMARY KEY,

                          transaction_id VARCHAR(50) NOT NULL UNIQUE,

                          transaction_type VARCHAR(50) NOT NULL,

                          status VARCHAR(30) NOT NULL,

                          description VARCHAR(255),

                          created_at TIMESTAMP NOT NULL,

                          updated_at TIMESTAMP

);

CREATE TABLE ledger_entries (

                                id BIGSERIAL PRIMARY KEY,

                                journal_id BIGINT NOT NULL,

                                account_number VARCHAR(30) NOT NULL,

                                entry_type VARCHAR(20) NOT NULL,

                                amount NUMERIC(19,2) NOT NULL,

                                balance_after NUMERIC(19,2) NOT NULL,

                                currency VARCHAR(10) NOT NULL,

                                created_at TIMESTAMP NOT NULL,

                                CONSTRAINT fk_ledger_journal
                                    FOREIGN KEY (journal_id)
                                        REFERENCES journals(id)
                                        ON DELETE RESTRICT

);

CREATE INDEX idx_journal_transaction_id
    ON journals(transaction_id);

CREATE INDEX idx_ledger_account_number
    ON ledger_entries(account_number);

CREATE INDEX idx_ledger_journal_id
    ON ledger_entries(journal_id);