/**
 * パッケージ
 */
CREATE OR REPLACE PACKAGE TEST_PKG
IS
    /** 参照型カーソル */
    TYPE REF_CUR_TYPE IS REF CURSOR;
    
    /**
     * オブジェクト型でインサート
     */
    PROCEDURE TEST_INSERT_PROC(obj IN TEST_OBJ);
    
    /**
     * カーソルを取得
     */
    PROCEDURE TEST_FIND_PROC(ref_cur OUT REF_CUR_TYPE);
    
    /**
     * 引数を更新
     */
    PROCEDURE TEST_UPDATE_PROC(arg1 IN VARCHAR2, arg2 IN VARCHAR2, arg3 IN VARCHAR2);
    
    /**
     * 日付計算
     */
    FUNCTION TEST_DATE_FUNC(yyyy IN NUMBER, mm IN NUMBER, dd IN NUMBER) RETURN TIMESTAMP;
    
    /**
     * 配列を登録
     */
    PROCEDURE TEST_INSERT_VARRAY(arg IN TEST_VARRAY);
    
    /**
     * 配列を登録
     */
    PROCEDURE TEST_INSERT_TABLE_TYPE(arg IN TEST_TABLE_TYPE);

    /**
     * CLOBを登録
     */
    PROCEDURE TEST_INSERT_CLOB(lob IN CLOB);
    
    /**
     * BLOBを登録
     */
    PROCEDURE TEST_INSERT_BLOB(lob IN BLOB);
    
    /**
     * 日付を登録
     */
    PROCEDURE TEST_INSERT_DATETIME(arg1 IN DATE, arg2 IN TIMESTAMP);

END;
/

/**
 * パッケージ BODY
 */
CREATE OR REPLACE PACKAGE BODY TEST_PKG
IS
    /**
     * オブジェクト型でインサート
     */
    PROCEDURE TEST_INSERT_PROC(obj IN TEST_OBJ)
    IS
        seq NUMBER;
    BEGIN
        SELECT TEST_SEQ.NEXTVAL INTO seq FROM DUAL;

        INSERT INTO TEST_TABLE VALUES (
             seq
            ,obj.HOGE1
            ,obj.HOGE2
            ,obj.HOGE3
            ,SYSDATE
            ,SYSDATE
        );
    END;
    
    /**
     * カーソルを取得
     */
    PROCEDURE TEST_FIND_PROC(ref_cur OUT REF_CUR_TYPE)
    IS
    BEGIN
        OPEN ref_cur FOR SELECT * FROM TEST_TABLE ORDER BY ID;
    END;

    /**
     * 引数を更新
     */
    PROCEDURE TEST_UPDATE_PROC(arg1 IN VARCHAR2, arg2 IN VARCHAR2, arg3 IN VARCHAR2)
    IS
    BEGIN
        UPDATE TEST_TABLE SET HOGE1 = arg1, HOGE2 = arg2, HOGE3 = arg3
        WHERE HOGE1 IS NULL
           OR HOGE2 IS NULL
           OR HOGE3 IS NULL;
    END;
    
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
     * 配列を登録
     */
    PROCEDURE TEST_INSERT_VARRAY(arg IN TEST_VARRAY)
    IS
        obj TEST_OBJ;
    BEGIN
        obj := TEST_OBJ();
        obj.HOGE1 := arg(1);
        obj.HOGE2 := arg(2);
        obj.HOGE3 := arg(3);
        TEST_INSERT_PROC(obj);
    END;

    /**
     * 配列を登録
     */
    PROCEDURE TEST_INSERT_TABLE_TYPE(arg IN TEST_TABLE_TYPE)
    IS
        obj TEST_OBJ;
    BEGIN
        obj := TEST_OBJ();
        obj.HOGE1 := arg(1);
        obj.HOGE2 := arg(2);
        obj.HOGE3 := arg(3);
        TEST_INSERT_PROC(obj);
    END;

    /**
     * CLOBを登録
     */
    PROCEDURE TEST_INSERT_CLOB(lob IN CLOB)
    IS
        seq NUMBER;
    BEGIN
        SELECT TEST_SEQ.NEXTVAL INTO seq FROM DUAL;

        INSERT INTO TEST_CLOB VALUES (
             seq
            ,lob
            ,SYSDATE
            ,SYSDATE
        );
    END;
    
    /**
     * BLOBを登録
     */
    PROCEDURE TEST_INSERT_BLOB(lob IN BLOB)
    IS
        seq NUMBER;
    BEGIN
        SELECT TEST_SEQ.NEXTVAL INTO seq FROM DUAL;

        INSERT INTO TEST_BLOB VALUES (
             seq
            ,lob
            ,SYSDATE
            ,SYSDATE
        );
    END;
    
    /**
     * 日付を登録
     */
    PROCEDURE TEST_INSERT_DATETIME(arg1 IN DATE, arg2 IN TIMESTAMP)
    IS
        seq NUMBER;
    BEGIN
        SELECT TEST_SEQ.NEXTVAL INTO seq FROM DUAL;

        INSERT INTO TEST_DATETIME VALUES (
             seq
            ,arg1
            ,arg2
        );
    END;

END;
/
