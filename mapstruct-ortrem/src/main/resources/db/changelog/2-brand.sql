CREATE TABLE brand
(
    id         UUID         NOT NULL,
    name       VARCHAR(255) NOT NULL,
    created_ts TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_ts TIMESTAMP WITHOUT TIME ZONE,
    deleted_ts TIMESTAMP WITHOUT TIME ZONE,
    created_by VARCHAR(255),
    updated_by VARCHAR(255),
    deleted_by VARCHAR(255),
    version    INTEGER NOT NULL,
    CONSTRAINT pk_brand PRIMARY KEY (id)
);