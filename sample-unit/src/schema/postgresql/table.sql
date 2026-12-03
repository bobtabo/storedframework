-- Database: postgres
-- DROP DATABASE postgres;

CREATE DATABASE postgres
  WITH OWNER = postgres
       ENCODING = 'UTF8'
       TABLESPACE = pg_default;

-- Table: t_test_table
DROP TABLE t_test_table;

CREATE TABLE t_test_table
(
  id integer NOT NULL DEFAULT 0,
  hoge1 character varying(50),
  hoge2 character varying(50),
  hoge3 character varying(50),
  create_date timestamp without time zone,
  update_date timestamp without time zone,
  CONSTRAINT pk_test_table PRIMARY KEY (id)
) 
WITHOUT OIDS;
ALTER TABLE t_test_table OWNER TO postgres;

-- Table: t_test_lob

DROP TABLE t_test_lob;

CREATE TABLE t_test_lob
(
  id integer NOT NULL,
  hoge_blob oid,
  hoge_clob text,
  create_date timestamp without time zone,
  update_date timestamp without time zone,
  CONSTRAINT pk_test_lob PRIMARY KEY (id)
) 
WITHOUT OIDS;
ALTER TABLE t_test_lob OWNER TO postgres;
