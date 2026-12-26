CREATE TABLE product_categories (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

    name VARCHAR(100) NOT NULL,

    description VARCHAR(500),

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT uk_product_categories_name UNIQUE (name)
);


CREATE TABLE products (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

    category_id BIGINT NOT NULL,

    name VARCHAR(200) NOT NULL,

    description TEXT,

    brand VARCHAR(100),

    approval_status VARCHAR(30) NOT NULL DEFAULT 'PENDING_APPROVAL',

    is_active BOOLEAN NOT NULL DEFAULT TRUE,

    created_by BIGINT NOT NULL,

    reviewed_by BIGINT,

    reviewed_at TIMESTAMPTZ,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_products_category
        FOREIGN KEY (category_id) REFERENCES product_categories(id),

    CONSTRAINT fk_products_creator
        FOREIGN KEY (created_by) REFERENCES users(id),

    CONSTRAINT fk_products_reviewer
        FOREIGN KEY (reviewed_by) REFERENCES users(id),

    CONSTRAINT chk_products_approval_status
        CHECK (approval_status IN ('PENDING_APPROVAL', 'APPROVED', 'REJECTED'))
);


CREATE TABLE product_variants (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

    product_id BIGINT NOT NULL,

    sku VARCHAR(100) NOT NULL,

    variant_name VARCHAR(150) NOT NULL,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_variants_product
        FOREIGN KEY (product_id) REFERENCES products(id),

    CONSTRAINT uk_variants_sku UNIQUE (sku),

    CONSTRAINT uk_product_variant_name UNIQUE (product_id, variant_name)
);


CREATE TABLE merchant_listings (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

    merchant_id BIGINT NOT NULL,

    variant_id BIGINT NOT NULL,

    price NUMERIC(19, 2) NOT NULL,

    stock_quantity INTEGER NOT NULL DEFAULT 0,

    is_active BOOLEAN NOT NULL DEFAULT TRUE,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_listing_merchant
        FOREIGN KEY (merchant_id) REFERENCES merchants(id),

    CONSTRAINT fk_listing_variant
        FOREIGN KEY (variant_id) REFERENCES product_variants(id),

    CONSTRAINT uk_merchant_variant
        UNIQUE (merchant_id, variant_id),

    CONSTRAINT chk_listing_price
        CHECK (price > 0),

    CONSTRAINT chk_listing_stock
        CHECK (stock_quantity >= 0)
);
CREATE INDEX idx_products_category
    ON products(category_id);

CREATE INDEX idx_products_approval_status
    ON products(approval_status);

CREATE INDEX idx_variants_product
    ON product_variants(product_id);

CREATE INDEX idx_listings_variant
    ON merchant_listings(variant_id);