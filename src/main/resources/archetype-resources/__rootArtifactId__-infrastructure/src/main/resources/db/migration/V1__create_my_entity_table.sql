CREATE TABLE my_entity
(
    id            UUID         NOT NULL,
    name          VARCHAR(255) NOT NULL,
    version       BIGINT       NOT NULL,
    last_modified TIMESTAMPTZ  NOT NULL,
    CONSTRAINT pk_my_entity PRIMARY KEY (id)
);
