CREATE TABLE cloth
(
    id   UUID         NOT NULL,
    name VARCHAR(255) NOT NULL,
    size VARCHAR(255) NOT NULL,
    type VARCHAR(255) NOT NULL,
    CONSTRAINT pk_cloth PRIMARY KEY (id)
);
