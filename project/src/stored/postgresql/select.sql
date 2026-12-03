----------------------------------------------
-- 検索ストアド
--
-- $Id: select.sql 334 2008-11-25 03:59:50Z nagashiba $
----------------------------------------------

----------------------------------------------
-- データ検索
----------------------------------------------
CREATE OR REPLACE FUNCTION find_test_table(OUT ref refcursor) AS
$BODY$
BEGIN

    OPEN $1 FOR SELECT * FROM t_test_table ORDER BY id;

END;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;

----------------------------------------------
-- データ検索
----------------------------------------------
CREATE OR REPLACE FUNCTION find_test_table(OUT ref refcursor, IN arg1 character varying, IN arg2 character varying, IN arg3 character varying) AS
$BODY$
DECLARE
    sSql character varying(1024) := '';
BEGIN
    select create_find_sql($2, $3, $4) into sSql;
    OPEN $1 FOR execute sSql;
END;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;

----------------------------------------------
-- データ検索（配列パラメータ）
----------------------------------------------
CREATE OR REPLACE FUNCTION find_test_table(OUT ref refcursor, IN args character varying[]) AS
$BODY$
DECLARE
	sSql character varying(1024) := '';
BEGIN
	select create_find_sql($2[1], $2[2], $2[3]) into sSql;
	OPEN $1 FOR execute sSql;
END;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;

----------------------------------------------
-- LOB（OID）検索
----------------------------------------------
CREATE OR REPLACE FUNCTION find_test_lob(OUT ref refcursor) AS
$BODY$
begin

	open $1 for select * from t_test_lob;

end;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;

----------------------------------------------
-- LOB（OID）検索
----------------------------------------------
CREATE OR REPLACE FUNCTION test_find_lob(OUT ref refcursor, IN arg1 integer, IN arg2 character varying) AS
$BODY$
DECLARE
    sSql character varying(1024) := '';
BEGIN
    select create_find_lob_oid_sql($2, $3) into sSql;
    OPEN $1 FOR EXECUTE sSql;
END;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;

----------------------------------------------
-- LOB（BYTEA）検索
----------------------------------------------
CREATE OR REPLACE FUNCTION find_test_lob_bytea(OUT ref refcursor) AS
$BODY$
begin

	open $1 for select * from t_test_lob_bytea;

end;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;

----------------------------------------------
-- LOB（BYTEA）検索
----------------------------------------------
CREATE OR REPLACE FUNCTION test_find_lob_bytea(OUT ref refcursor, IN arg1 integer, IN arg2 character varying) AS
$BODY$
DECLARE
    sSql character varying(1024) := '';
BEGIN
    select create_find_lob_bytea_sql($2, $3) into sSql;
    OPEN $1 FOR EXECUTE sSql;
END;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;

----------------------------------------------
-- データ検索（データ型パラメータ）
----------------------------------------------
CREATE OR REPLACE FUNCTION test_find_proc(OUT ref refcursor, IN obj "TEST_OBJ") AS
$BODY$
BEGIN
	perform test_find_proc($1, obj.HOGE1, obj.HOGE2, obj.HOGE3);
END;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;

----------------------------------------------
-- データ検索
----------------------------------------------
CREATE OR REPLACE FUNCTION test_find_func(obj "TEST_OBJ")
  RETURNS refcursor AS
$BODY$
DECLARE
    ref refcursor;
	sSql character varying(1024) := '';
BEGIN
	select create_find_sql($1.HOGE1, $1.HOGE2, $1.HOGE3) into sSql;
    raise notice '%', sSql;
    OPEN ref FOR execute sSql;

    RETURN ref;
END;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;
