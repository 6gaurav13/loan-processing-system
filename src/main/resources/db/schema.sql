CREATE TABLE IF NOT EXISTS loan_applications (
    id UUID PRIMARY KEY,
    application_id VARCHAR(50) NOT NULL UNIQUE,
    loan_type VARCHAR(20) NOT NULL,
    provider VARCHAR(20) NOT NULL,
    applicant_name VARCHAR(255) NOT NULL,
    applicant_email VARCHAR(255) NOT NULL,
    loan_amount NUMERIC(15, 2) NOT NULL,
    tenure_months INTEGER NOT NULL,
    status VARCHAR(20) NOT NULL,
    failure_reason TEXT,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

CREATE INDEX IF NOT EXISTS idx_loan_applications_loan_type ON loan_applications (loan_type);
CREATE INDEX IF NOT EXISTS idx_loan_applications_status ON loan_applications (status);

CREATE TABLE IF NOT EXISTS home_loan_logs (
    id UUID PRIMARY KEY,
    application_id VARCHAR(50) NOT NULL,
    log_level VARCHAR(20) NOT NULL,
    message TEXT NOT NULL,
    provider VARCHAR(20) NOT NULL,
    created_at TIMESTAMP NOT NULL
);

CREATE INDEX IF NOT EXISTS idx_home_loan_logs_application_id ON home_loan_logs (application_id);
