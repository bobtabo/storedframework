----------------------------------------------
-- その他ストアド
--
-- $Id: other.sql 14 2007-10-31 06:42:50Z nagashiba $
----------------------------------------------

----------------------------------------------
-- 日付計算
----------------------------------------------
CREATE OR REPLACE FUNCTION test_date_func(yyyy integer, mm integer, dd integer)
  RETURNS timestamp without time zone AS
$BODY$
DECLARE
    v_stamp TIMESTAMP;
BEGIN
    SELECT now() INTO v_stamp;
    v_stamp := add_months(v_stamp, yyyy * 12);
    v_stamp := add_months(v_stamp, mm);
    v_stamp := v_stamp + dd;
    RETURN v_stamp;
END;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;

----------------------------------------------
-- テストテーブル検索SQLの作成
----------------------------------------------
CREATE OR REPLACE FUNCTION create_find_sql(arg1 character varying, arg2 character varying, arg3 character varying)
  RETURNS character varying AS
$BODY$
DECLARE
    sSql character varying(1024) := '';

    w_hoge1 T_TEST_TABLE.HOGE1%TYPE := COALESCE($1, '');
    w_hoge2 T_TEST_TABLE.HOGE2%TYPE := COALESCE($2, '');
    w_hoge3 T_TEST_TABLE.HOGE3%TYPE := COALESCE($3, '');
BEGIN
    sSql := sSql || 'SELECT * FROM T_TEST_TABLE ';

    IF octet_length(w_hoge1) = 0 THEN
        sSql := sSql || ' WHERE ' || octet_length(w_hoge1) || ' = 0';
    ELSE
        w_hoge1 := '%' || w_hoge1 || '%';
        sSql := sSql || ' WHERE HOGE1 ' || quote_literal(w_hoge1);
    END IF;
    IF octet_length(w_hoge2) = 0 THEN
        sSql := sSql || ' AND ' || octet_length(w_hoge2) || ' = 0';
    ELSE
        w_hoge2 := '%' || w_hoge2 || '%';
        sSql := sSql || ' AND HOGE2 LIKE ' || quote_literal(w_hoge2);
    END IF;
    IF octet_length(w_hoge3) = 0 THEN
        sSql := sSql || ' AND ' || octet_length(w_hoge3) || ' = 0';
    ELSE
        w_hoge3 := '%' || w_hoge3 || '%';
        sSql := sSql || ' AND HOGE3 LIKE ' || quote_literal(w_hoge3);
    END IF;

    sSql := sSql || ' ORDER BY ID';

    raise notice '%', sSql;

    RETURN sSql;
END;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;
  
----------------------------------------------
-- LOB（OID）テストテーブル検索SQLの作成
----------------------------------------------
CREATE OR REPLACE FUNCTION create_find_lob_oid_sql(arg1 integer, arg2 character varying)
  RETURNS character varying AS
$BODY$
DECLARE
    sSql character varying(1024) := '';
BEGIN
    select create_find_lob_sql('', $1, $2) into sSql;
    RETURN sSql;
END;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;

----------------------------------------------
-- LOB（BYTEA）テストテーブル検索SQLの作成
----------------------------------------------
CREATE OR REPLACE FUNCTION create_find_lob_bytea_sql(arg1 integer, arg2 character varying)
  RETURNS character varying AS
$BODY$
DECLARE
    sSql character varying(1024) := '';
BEGIN
    select create_find_lob_sql('bytea', $1, $2) into sSql;
    RETURN sSql;
END;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;

----------------------------------------------
-- LOBテストテーブル検索SQLの作成
----------------------------------------------
CREATE OR REPLACE FUNCTION create_find_lob_sql(arg1 character, arg2 integer, arg3 character varying)
  RETURNS character varying AS
$BODY$
DECLARE
    sSql character varying(1024) := 'SELECT * FROM T_TEST_LOB';

    w_id   T_TEST_LOB.ID%TYPE := COALESCE($2, -1);
    w_name T_TEST_LOB.HOGE_FILE_NAME%TYPE := COALESCE($3, '');
BEGIN
	IF $1 = 'bytea' THEAN
		sSql := sSql || '_BYTEA';
	END IF;
	
    IF w_id < 0 THEN
        sSql := sSql || ' WHERE ' || w_id || ' < 0';
    ELSE
        sSql := sSql || ' WHERE ID = ' || w_id;
    END IF;
    IF octet_length(w_name) = 0 THEN
        sSql := sSql || ' AND ' || octet_length(w_name) || ' = 0';
    ELSE
        w_name := '%' || w_name || '%';
        sSql := sSql || ' AND HOGE_FILE_NAME LIKE ' || quote_literal(w_name);
    END IF;

    sSql := sSql || ' ORDER BY ID';

    raise notice '%', sSql;

    RETURN sSql;

END;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;
