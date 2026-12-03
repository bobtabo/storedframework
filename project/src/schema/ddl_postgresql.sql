----------------------------------------------
-- スキーマ定義
--
-- $Id: ddl_postgresql.sql 14 2007-10-31 06:42:50Z nagashiba $
----------------------------------------------

----------------------------------------------
-- データベース
----------------------------------------------
-- DROP DATABASE postgres;

-- CREATE DATABASE postgres
--   WITH OWNER = postgres
--        ENCODING = 'UTF8'
--        TABLESPACE = pg_default;

----------------------------------------------
-- テスト用テーブル
----------------------------------------------
--DROP TABLE t_test_table;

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

----------------------------------------------
-- LOB（OID）テスト用テーブル
----------------------------------------------
-- DROP TABLE t_test_lob;

CREATE TABLE t_test_lob
(
  id integer NOT NULL,
  hoge_file_name character varying(100),
  hoge_blob oid,
  hoge_clob text,
  create_date timestamp without time zone,
  update_date timestamp without time zone,
  CONSTRAINT pk_test_lob PRIMARY KEY (id)
) 
WITHOUT OIDS;
ALTER TABLE t_test_lob OWNER TO postgres;

----------------------------------------------
-- LOB（BYTEA）テスト用テーブル
----------------------------------------------
-- DROP TABLE t_test_lob_bytea;

CREATE TABLE t_test_lob_bytea
(
  id integer NOT NULL,
  hoge_file_name character varying(100),
  hoge_blob bytea,
  hoge_clob text,
  create_date timestamp without time zone,
  update_date timestamp without time zone,
  CONSTRAINT pk_test_lob_bytea PRIMARY KEY (id)
) 
WITHOUT OIDS;
ALTER TABLE t_test_lob_bytea OWNER TO postgres;

----------------------------------------------
-- 日付テスト用テーブル
----------------------------------------------
-- DROP TABLE t_test_datetime;

CREATE TABLE t_test_datetime
(
  id integer NOT NULL,
  hoge_date date,
  hoge_stamp timestamp without time zone,
  CONSTRAINT pk_test_datetime PRIMARY KEY (id)
) 
WITHOUT OIDS;
ALTER TABLE t_test_datetime OWNER TO postgres;

----------------------------------------------
-- テスト用シーケンス
----------------------------------------------
DROP SEQUENCE seq_test_table;

CREATE SEQUENCE test_seq
  INCREMENT 1
  MINVALUE 1
  MAXVALUE 9223372036854775807
  START 1
  CACHE 1;
ALTER TABLE test_seq OWNER TO postgres;

----------------------------------------------
-- LOBテスト用シーケンス
----------------------------------------------
-- DROP SEQUENCE test_lob_seq;

CREATE SEQUENCE test_lob_seq
  INCREMENT 1
  MINVALUE 1
  MAXVALUE 9223372036854775807
  START 9
  CACHE 1;
ALTER TABLE test_lob_seq OWNER TO postgres;

----------------------------------------------
-- テスト用データ型
----------------------------------------------
-- Type: "TEST_OBJ"
CREATE TYPE "TEST_OBJ" AS
   (id integer,
    hoge1 character varying,
    hoge2 character varying,
    hoge3 character varying);
ALTER TYPE "TEST_OBJ" OWNER TO postgres;
