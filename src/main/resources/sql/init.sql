CREATE SCHEMA IF NOT EXISTS messenger
    AUTHORIZATION postgres;

CREATE TABLE IF NOT EXISTS messenger.messages
(
    sent_at timestamp without time zone NOT NULL,
    sender character varying(50) COLLATE pg_catalog."default" NOT NULL,
    recipient character varying(50) COLLATE pg_catalog."default" NOT NULL,
    text text COLLATE pg_catalog."default" NOT NULL,
    id bigint NOT NULL GENERATED ALWAYS AS IDENTITY ( INCREMENT 1 START 1 MINVALUE 1 MAXVALUE 9223372036854775807 CACHE 1 )
)

TABLESPACE pg_default;

ALTER TABLE IF EXISTS messenger.messages
    OWNER to postgres;

CREATE TABLE IF NOT EXISTS messenger.users
(
    login character varying(50) COLLATE pg_catalog."default" NOT NULL,
    password character varying(255) COLLATE pg_catalog."default" NOT NULL,
    full_name character varying(255) COLLATE pg_catalog."default" NOT NULL,
    reg_date timestamp without time zone NOT NULL,
    role character varying(20) COLLATE pg_catalog."default" NOT NULL,
    birth_date timestamp without time zone NOT NULL,
    CONSTRAINT user_pkey PRIMARY KEY (login)
)

TABLESPACE pg_default;

ALTER TABLE IF EXISTS messenger.users
    OWNER to postgres;