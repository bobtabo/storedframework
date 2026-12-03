----------------------------------------------
-- 更新ストアド
--
-- $Id: update.sql 14 2007-10-31 06:42:50Z nagashiba $
----------------------------------------------

----------------------------------------------
-- 
----------------------------------------------
CREATE PROCEDURE `test_update_clob`(IN arg1 integer, IN arg2 text)
BEGIN
    UPDATE T_TEST_LOB
       SET HOGE_CLOB = $2, UPDATE_DATE = now()
     WHERE ID = $1;
END;

----------------------------------------------
-- 
----------------------------------------------
CREATE PROCEDURE `test_update_lob`(IN arg1 integer, IN arg2 VARCHAR, IN arg3 BLOB, IN arg4 TEXT)
BEGIN
    UPDATE T_TEST_LOB
       SET HOGE_FILE_NAME = $2, HOGE_BLOB = $3, HOGE_CLOB = $4, UPDATE_DATE = now()
     WHERE ID = $1;
END;

----------------------------------------------
-- 
----------------------------------------------
CREATE PROCEDURE `test_update_proc`(IN obj "TEST_OBJ")
BEGIN
    UPDATE T_TEST_TABLE
       SET HOGE1 = $1.HOGE1, HOGE2 = $1.HOGE2, HOGE3 = $1.HOGE3, UPDATE_DATE = now()
     WHERE ID = $1.ID;
END;
