----------------------------------------------
-- 検索ストアド
--
-- $Id: select.sql 14 2007-10-31 06:42:50Z nagashiba $
----------------------------------------------

----------------------------------------------
-- 
----------------------------------------------
CREATE FUNCTION `test_find_func`(obj "TEST_OBJ") RETURNS refcursor
DECLARE
    ref refcursor;
    sSql VARCHAR(1024) := '';

    w_hoge1 T_TEST_TABLE.HOGE1%TYPE := $2;
    w_hoge2 T_TEST_TABLE.HOGE2%TYPE := $3;
    w_hoge3 T_TEST_TABLE.HOGE3%TYPE := $4;
BEGIN
    sSql := sSql || 'SELECT * FROM T_TEST_TABLE ';

    IF octet_length(w_hoge1) = 0 THEN
        sSql := sSql || ' WHERE ' || octet_length(w_hoge1) || ' = 0';
    ELSE
        w_hoge1 := '%' || w_hoge1 || '%';
        sSql := sSql || ' WHERE HOGE1 ' || quote_literal(w_hoge1);
    END IF;
    IF octet_length(w_hoge2) IS NULL THEN
        sSql := sSql || ' AND ' || octet_length(w_hoge2) || ' = 0';
    ELSE
        w_hoge2 := '%' || w_hoge2 || '%';
        sSql := sSql || ' AND HOGE2 LIKE ' || quote_literal(w_hoge2);
    END IF;
    IF octet_length(w_hoge3) IS NULL THEN
        sSql := sSql || ' AND ' || octet_length(w_hoge3) || ' = 0';
    ELSE
        w_hoge3 := '%' || w_hoge3 || '%';
        sSql := sSql || ' AND HOGE3 LIKE ' || quote_literal(w_hoge3);
    END IF;

    sSql := sSql || ' ORDER BY ID';

    raise notice '%', sSql;

    OPEN ref FOR execute sSql;
    RETURN ref;
END;

----------------------------------------------
-- 
----------------------------------------------
CREATE PROCEDURE `find_test_lob`(OUT ref refcursor)
begin

	open $1 for select * from t_test_lob;

end;

----------------------------------------------
-- 
----------------------------------------------
CREATE PROCEDURE `find_test_table`(OUT ref refcursor)
BEGIN

    OPEN $1 FOR SELECT * FROM t_test_table ORDER BY id;

END;

----------------------------------------------
-- 
----------------------------------------------
CREATE PROCEDURE `test_find_lob`(OUT ref refcursor, IN arg1 INT, IN arg2 VARCHAR)
DECLARE
    sSql VARCHAR(1024) := '';
BEGIN
    select create_find_sql($2, $3) into sSql;
    OPEN $1 FOR EXECUTE sSql;
END;

----------------------------------------------
-- 
----------------------------------------------
CREATE PROCEDURE `test_find_proc`(OUT ref refcursor, IN arg1 VARCHAR, IN arg2 VARCHAR, IN arg3 VARCHAR)
DECLARE
    sSql VARCHAR(1024) := '';
BEGIN
    select create_find_sql($2, $3, $4) into sSql;
    OPEN $1 FOR execute sSql;
END;

----------------------------------------------
-- 
----------------------------------------------
CREATE PROCEDURE `test_find_proc`(OUT ref refcursor, IN args VARCHAR[])
DECLARE
	sSql VARCHAR(1024) := '';
BEGIN
	select create_find_sql($2[1], $2[2], $2[3]) into sSql;
	OPEN $1 FOR execute sSql;
END;

----------------------------------------------
-- 
----------------------------------------------
CREATE PROCEDURE `test_find_proc`(OUT ref refcursor, IN obj "TEST_OBJ")
BEGIN
	call test_find_proc($1, obj.HOGE1, obj.HOGE2, obj.HOGE3);
END;
