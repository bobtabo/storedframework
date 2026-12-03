----------------------------------------------
-- 削除ストアド
--
-- $Id: delete.sql 14 2007-10-31 06:42:50Z nagashiba $
----------------------------------------------

----------------------------------------------
-- LOB（OID）削除
----------------------------------------------
CREATE OR REPLACE FUNCTION delete_test_lob(arg integer)
  RETURNS void AS
$BODY$
BEGIN

    DELETE FROM T_TEST_LOB WHERE ID = $1;

END;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;
  
----------------------------------------------
-- LOB（BYTEA）削除
----------------------------------------------
CREATE OR REPLACE FUNCTION delete_test_lob_bytea(arg integer)
  RETURNS void AS
$BODY$
BEGIN

    DELETE FROM T_TEST_LOB_BYTEA WHERE ID = $1;

END;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;

----------------------------------------------
-- データ削除
----------------------------------------------
CREATE OR REPLACE FUNCTION delete_test_table(arg integer)
  RETURNS void AS
$BODY$
BEGIN

    DELETE FROM T_TEST_TABLE WHERE ID = $1;

END;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;
