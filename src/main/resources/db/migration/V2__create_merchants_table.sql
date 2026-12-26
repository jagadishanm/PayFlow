
CREATE TABLE merchants (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

    user_id BIGINT NOT NULL UNIQUE,

    business_name VARCHAR(150) NOT NULL,
    business_description TEXT,

    business_email VARCHAR(255) NOT NULL,
    business_phone VARCHAR(20) NOT NULL,
    business_address TEXT NOT NULL,

    approval_status VARCHAR(30) NOT NULL DEFAULT 'PENDING_APPROVAL',

    rejection_reason TEXT,

    reviewed_by BIGINT,
    reviewed_at TIMESTAMPTZ,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_merchant_user
        FOREIGN KEY (user_id) REFERENCES users(id),

    CONSTRAINT fk_merchant_reviewer
        FOREIGN KEY (reviewed_by) REFERENCES users(id),

    CONSTRAINT chk_merchant_approval_status
        CHECK (approval_status IN (
            'PENDING_APPROVAL',
            'APPROVED',
            'REJECTED'
        ))
);

CREATE INDEX idx_merchants_approval_status
    ON merchants(approval_status);
