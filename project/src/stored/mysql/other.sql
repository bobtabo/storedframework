#---------------------------------------------
# その他ストアド
#
# $Id: other.sql 14 2007-10-31 06:42:50Z nagashiba $
#---------------------------------------------

#---------------------------------------------
# 日付計算
#---------------------------------------------
CREATE FUNCTION `test_date_func`(yyyy INT, mm INT, dd INT) RETURNS timestamp
BEGIN
    DECLARE v_stamp timestamp DEFAULT NOW();

    v_stamp := v_stamp + interval yyyy year;
    v_stamp := v_stamp + interval mm month;
    v_stamp := v_stamp + dd;

    RETURN v_stamp;
END;

#---------------------------------------------
# テストテーブル検索SQLの作成
#---------------------------------------------
CREATE FUNCTION `create_find_sql`(arg1 VARCHAR, arg2 VARCHAR, arg3 VARCHAR) RETURNS VARCHAR
BEGIN
    DECLARE sSql VARCHAR(1024) := '';

    DECLARE w_hoge1 T_TEST_TABLE.HOGE1%TYPE := NVL($1, '');
    DECLARE w_hoge2 T_TEST_TABLE.HOGE2%TYPE := NVL($2, '');
    DECLARE w_hoge3 T_TEST_TABLE.HOGE3%TYPE := NVL($3, '');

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
  
#---------------------------------------------
# LOBテストテーブル検索SQLの作成
#---------------------------------------------
CREATE FUNCTION `create_find_lob_sql`(arg1 INT, arg2 VARCHAR) RETURNS VARCHAR
BEGIN
    DECLARE sSql VARCHAR(1024) := 'SELECT * FROM T_TEST_LOB';

    DECLARE w_id   T_TEST_LOB.ID%TYPE := NVL($1, -1);
    DECLARE w_name T_TEST_LOB.HOGE_FILE_NAME%TYPE := NVL($2, '');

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
