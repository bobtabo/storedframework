----------------------------------------------
-- 登録ストアド
--
-- $Id: insert.sql 334 2008-11-25 03:59:50Z nagashiba $
----------------------------------------------

----------------------------------------------
-- データ登録（パラメータなし）
----------------------------------------------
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

----------------------------------------------
-- データ登録（スカラー）
----------------------------------------------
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

----------------------------------------------
-- データ登録（配列パラメータ）
----------------------------------------------
CREATE OR REPLACE FUNCTION insert_test_array(args character varying[])
  RETURNS void AS
$BODY$
begin

    perform insert_test_table($1[1], $1[2], $1[3]);

end;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;

----------------------------------------------
-- データ登録（データ型）
----------------------------------------------
CREATE OR REPLACE FUNCTION test_insert_type(args "TEST_OBJ")
  RETURNS void AS
$BODY$
BEGIN
	perform insert_test_table(obj.HOGE1, obj.HOGE2, obj.HOGE3);
END;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;

----------------------------------------------
-- 日付登録
----------------------------------------------
CREATE OR REPLACE FUNCTION test_insert_datetime(arg1 date, arg2 timestamp without time zone)
  RETURNS void AS
$BODY$
BEGIN
    INSERT INTO t_test_datetime VALUES (
         nextval('test_seq')
        ,arg1
        ,arg2
    );
END;
$BODY$
  LANGUAGE 'plpgsql' VOLATILE;

----------------------------------------------
-- LOB（OID）登録
----------------------------------------------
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

----------------------------------------------
-- LOB（BYTEA）登録
----------------------------------------------
CREATE OR REPLACE FUNCTION insert_test_lob(hoge1 character varying, hoge2 bytea, hoge3 text)
  RETURNS void AS
$BODY$
BEGIN

	INSERT INTO t_test_lob_bytea VALUES (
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
  