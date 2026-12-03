-- Function: insert_test_table
CREATE OR REPLACE FUNCTION insert_test_table(hoge1 character varying, hoge2 character varying, hoge3 character varying)
  RETURNS void AS
$BODY$
BEGIN

	INSERT INTO t_test_table VALUES (
		 nextval('test_seq')
		,$1
		,$2
		,$3
		,now()
		,now()
	);
	
END;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;
ALTER FUNCTION insert_test_table(hoge1 character varying, hoge2 character varying, hoge3 character varying) OWNER TO postgres;

-- Function: insert_test_lob
CREATE OR REPLACE FUNCTION insert_test_lob(hoge1 character varying, hoge2 oid, hoge3 text)
  RETURNS void AS
$BODY$
BEGIN

	INSERT INTO t_test_lob VALUES (
		 nextval('test_lob_seq')
		,$1
		,$2
		,$3
		,now()
		,now()
	);

END;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;
ALTER FUNCTION insert_test_lob(hoge1 character varying, hoge2 oid, hoge3 text) OWNER TO postgres;

-- Function: insert_test_array(args character varying)
CREATE OR REPLACE FUNCTION insert_test_array(args character varying[])
  RETURNS void AS
$BODY$
begin

perform insert_test_table($1[1], $1[2], $1[3]);

end;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;
ALTER FUNCTION insert_test_array(args character varying[]) OWNER TO postgres;

-- Function: find_test_table(OUT ref refcursor)
CREATE OR REPLACE FUNCTION find_test_table(OUT ref refcursor) AS
$BODY$
BEGIN

    OPEN $1 FOR SELECT * FROM t_test_table ORDER BY id;

END;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;
ALTER FUNCTION find_test_table(OUT ref refcursor) OWNER TO postgres;

-- Function: insert_test_table2()
CREATE OR REPLACE FUNCTION insert_test_table2()
  RETURNS void AS
$BODY$begin

insert into t_test_table values (
     nextval('test_seq')
    ,'引数なし１'
    ,'引数なし２'
    ,'引数なし３'
    ,now()
    ,now()
);

end;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;
ALTER FUNCTION insert_test_table2() OWNER TO postgres;

-- Function: find_sysdate()
CREATE OR REPLACE FUNCTION find_sysdate()
  RETURNS timestamp without time zone AS
$BODY$begin

return now();

end;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;
ALTER FUNCTION find_sysdate() OWNER TO postgres;

-- LOBを検索
CREATE OR REPLACE FUNCTION test_find_lob(ref refcursor, arg1 integer, arg2 character varying)
  RETURNS void AS
$BODY$
DECLARE
    sSql character varying(1024) := 'SELECT * FROM TEST_LOB';
    w_id   T_TEST_LOB.ID%TYPE := $2;
    w_name T_TEST_LOB.HOGE_FILE_NAME%TYPE := $3;
BEGIN
    IF w_id IS NULL THEN
        sSql := sSql || ' WHERE ' || w_id || ' IS NULL';
    ELSE
        sSql := sSql || ' WHERE ID = ' || w_id;
    END IF;
    IF w_name IS NULL THEN
        sSql := sSql || ' AND ' || w_name || ' IS NULL';
    ELSE
        w_name := '%' || w_name || '%';
        sSql := sSql || ' AND HOGE_FILE_NAME LIKE ' || w_name;
    END IF;

    sSql := sSql || ' ORDER BY ID';

    OPEN $1 FOR EXECUTE sSql;

END;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;
ALTER FUNCTION test_find_lob(ref refcursor, arg1 integer, arg2 character varying) OWNER TO postgres;

-- LOBを検索
CREATE OR REPLACE FUNCTION find_test_lob(OUT ref refcursor) AS
$BODY$
begin
	open $1 for select * from t_test_lob;
end;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;
ALTER FUNCTION find_test_lob(OUT ref refcursor) OWNER TO postgres;
