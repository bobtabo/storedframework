----------------------------------------------
-- 更新ストアド
--
-- $Id: update.sql 334 2008-11-25 03:59:50Z nagashiba $
----------------------------------------------

----------------------------------------------
-- CLOB更新
----------------------------------------------
CREATE OR REPLACE FUNCTION test_update_clob(arg1 integer, arg2 text)
  RETURNS void AS
$BODY$
BEGIN
    UPDATE T_TEST_LOB
       SET HOGE_CLOB = $2, UPDATE_DATE = now()
     WHERE ID = $1;
END;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;

----------------------------------------------
-- LOB（OID）& CLOB更新
----------------------------------------------
CREATE OR REPLACE FUNCTION test_update_lob(arg1 integer, arg2 character varying, arg3 oid, arg4 text)
  RETURNS void AS
$BODY$
BEGIN
    UPDATE T_TEST_LOB_bytea
       SET HOGE_FILE_NAME = $2, HOGE_BLOB = $3, HOGE_CLOB = $4, UPDATE_DATE = now()
     WHERE ID = $1;
END;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;

----------------------------------------------
-- データ更新（データ型）
----------------------------------------------
CREATE OR REPLACE FUNCTION test_update_proc(obj "TEST_OBJ")
  RETURNS void AS
$BODY$
BEGIN
    UPDATE T_TEST_TABLE
       SET HOGE1 = $1.HOGE1, HOGE2 = $1.HOGE2, HOGE3 = $1.HOGE3, UPDATE_DATE = now()
     WHERE ID = $1.ID;
END;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;
