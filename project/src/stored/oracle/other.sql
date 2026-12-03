/*
 * その他ストアド
 *
 * $Id: other.sql 78 2007-11-06 06:40:27Z nagashiba $
 */
CREATE OR REPLACE PACKAGE OTHER_PKG
IS

    /**
     * 日付計算
     */
    FUNCTION TEST_DATE_FUNC(yyyy IN NUMBER, mm IN NUMBER, dd IN NUMBER) RETURN TIMESTAMP;

    /**
     * テストテーブル検索SQLの作成
     */
    FUNCTION CREATE_FIND_SQL(arg1 IN T_TEST_TABLE.HOGE1%TYPE, arg2 IN T_TEST_TABLE.HOGE2%TYPE, arg3 IN T_TEST_TABLE.HOGE3%TYPE) RETURN VARCHAR2;

    /**
     * テストテーブル検索SQLの作成
     */
    FUNCTION CREATE_FIND_LOB_SQL(arg1 IN T_TEST_LOB.ID%TYPE, arg2 IN T_TEST_LOB.HOGE_FILE_NAME%TYPE) RETURN VARCHAR2;

    /**
     * テストテーブル登録SQLの作成
     */
    FUNCTION CREATE_INSERT_OTHER_TYPE_SQL(arg IN VARCHAR2) RETURN VARCHAR2;

    /**
     * テストテーブル検索SQLの作成
     */
    FUNCTION CREATE_FIND_OTHER_TYPE_SQL(id IN NUMBER, arg IN VARCHAR2) RETURN VARCHAR2;
    
    /**
     * BFILE
     */
    PROCEDURE CREATE_LOAD_BFILE(arg IN VARCHAR2);
     
END;
/

CREATE OR REPLACE PACKAGE BODY OTHER_PKG
IS

    /**
     * 日付計算
     */
    FUNCTION TEST_DATE_FUNC(yyyy IN NUMBER, mm IN NUMBER, dd IN NUMBER) RETURN TIMESTAMP
    IS
        v_stamp TIMESTAMP;
    BEGIN
        SELECT SYSDATE INTO v_stamp FROM DUAL;
        v_stamp := add_months(v_stamp, yyyy * 12);
        v_stamp := add_months(v_stamp, mm);
        v_stamp := v_stamp + dd;
        RETURN v_stamp;
    END;


    /**
     * テストテーブル検索SQLの作成
     */
    FUNCTION CREATE_FIND_SQL(arg1 IN T_TEST_TABLE.HOGE1%TYPE, arg2 IN T_TEST_TABLE.HOGE2%TYPE, arg3 IN T_TEST_TABLE.HOGE3%TYPE) RETURN VARCHAR2
    IS
        sSql VARCHAR2(1024) := '';

        w_hoge1 T_TEST_TABLE.HOGE1%TYPE := arg1;
        w_hoge2 T_TEST_TABLE.HOGE2%TYPE := arg2;
        w_hoge3 T_TEST_TABLE.HOGE3%TYPE := arg3;
    BEGIN
        sSql := sSql || 'SELECT * FROM T_TEST_TABLE ';

        IF w_hoge1 IS NULL THEN
            sSql := sSql || ' WHERE :hogehoge1 IS NULL';
        ELSE
            w_hoge1 := '%' || w_hoge1 || '%';
            sSql := sSql || ' WHERE HOGE1 LIKE :hogehoge1';
        END IF;
        IF w_hoge2 IS NULL THEN
            sSql := sSql || ' AND :hogehoge2 IS NULL';
        ELSE
            w_hoge2 := '%' || w_hoge2 || '%';
            sSql := sSql || ' AND HOGE2 LIKE :hogehoge2';
        END IF;
        IF w_hoge3 IS NULL THEN
            sSql := sSql || ' AND :hogehoge3 IS NULL';
        ELSE
            w_hoge3 := '%' || w_hoge3 || '%';
            sSql := sSql || ' AND HOGE3 LIKE :hogehoge3';
        END IF;

        sSql := sSql || ' ORDER BY ID';
        
    RETURN sSql;     
    END;

    /**
     * テストテーブル検索SQLの作成
     */
    FUNCTION CREATE_FIND_LOB_SQL(arg1 IN T_TEST_LOB.ID%TYPE, arg2 IN T_TEST_LOB.HOGE_FILE_NAME%TYPE) RETURN VARCHAR2
    IS
        sSql VARCHAR2(1024) := 'SELECT * FROM T_TEST_LOB';

        w_id   T_TEST_LOB.ID%TYPE := arg1;
        w_name T_TEST_LOB.HOGE_FILE_NAME%TYPE := arg2;
     BEGIN
        IF w_id < 0 THEN
            sSql := sSql || ' WHERE :id < 0';
        ELSE
            sSql := sSql || ' WHERE ID = :id';
        END IF;
        IF w_name IS NULL THEN
            sSql := sSql || ' AND :name IS NULL';
        ELSE
            w_name := '%' || w_name || '%';
            sSql := sSql || ' AND HOGE_FILE_NAME LIKE :name';
        END IF;

        sSql := sSql || ' ORDER BY ID';
        
        RETURN sSql;
    END;

    /**
     * テストテーブル登録SQLの作成
     */
    FUNCTION CREATE_INSERT_OTHER_TYPE_SQL(arg IN VARCHAR2) RETURN VARCHAR2
    IS
        sSql VARCHAR2(1024) := 'INSERT INTO T_TEST_';
    BEGIN
        sSql := sSql || arg;
        sSql := sSql || ' VALUES (:id, :hoge, :create_date, :update_date)';

        RETURN sSql;
    END;

    /**
     * テストテーブル検索SQLの作成
     */
    FUNCTION CREATE_FIND_OTHER_TYPE_SQL(id IN NUMBER, arg IN VARCHAR2) RETURN VARCHAR2
    IS
        sSql VARCHAR2(1024) := 'SELECT * FROM T_TEST_';
    BEGIN
        sSql := sSql || arg;
        
        IF id < 0 THEN
            sSql := sSql || ' WHERE :id < 0';
        ELSE
            sSql := sSql || ' WHERE ID = :id';
        END IF;
        
        sSql := sSql || ' ORDER BY ID';

        RETURN sSql;
    END;

    /**
     * BFILE
     */
    PROCEDURE CREATE_LOAD_BFILE(arg IN VARCHAR2)
    IS
        v_blob_locater  BLOB;
        v_handle        BFILE := BFILENAME('LOB_DATA_PATH', arg);
    
        v_amount        PLS_INTEGER;
        v_doffset       PLS_INTEGER := 1;
        v_soffset       PLS_INTEGER := 1;

    BEGIN
        DBMS_LOB.FILEOPEN(v_handle, dbms_lob.file_readonly);

        v_amount := DBMS_LOB.GETLENGTH(v_handle);

        INSERT INTO t_test_lob (
             id
            ,hoge_blob
        ) VALUES (
             seq_test_lob.NEXTVAL
            ,EMPTY_BLOB()
        ) RETURNING hoge_blob INTO v_blob_locater;
    
        DBMS_LOB.LOADBLOBFROMFILE(
             v_blob_locater
            ,v_handle
            ,v_amount
            ,v_doffset
            ,v_soffset
        );

        COMMIT;
        
        DBMS_LOB.FILECLOSE(v_handle);
    END;

END;
/
