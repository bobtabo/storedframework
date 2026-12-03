/*
 * 登録ストアド
 *
 * $Id: insert.sql 32 2007-11-01 15:02:01Z nagashiba $
 */
CREATE OR REPLACE PACKAGE INSERT_PKG
IS

    /**
     * データ登録（スカラー）
     */
    PROCEDURE INSERT_TEST_TABLE(arg1 IN T_TEST_TABLE.HOGE1%TYPE, arg2 IN T_TEST_TABLE.HOGE2%TYPE, arg3 IN T_TEST_TABLE.HOGE3%TYPE);    

    /**
     * 登録（引数なし）
     */
    PROCEDURE INSERT_TEST_TABLE;

    /**
     * オブジェクト型を登録
     */
    PROCEDURE INSERT_TEST_TABLE(obj IN TEST_OBJ);
    
    /**
     * 配列を登録
     */
    PROCEDURE INSERT_TEST_TABLE(arg IN TEST_VARRAY);
    
    /**
     * 配列を登録
     */
    PROCEDURE INSERT_TEST_TABLE(arg IN TEST_TABLE_TYPE);

    /**
     * 日付を登録
     */
    PROCEDURE INSERT_TEST_DATETIME(arg1 IN DATE, arg2 IN TIMESTAMP);
    
    /**
     * LOBを登録
     */
    PROCEDURE INSERT_TEST_LOB(arg1 IN T_TEST_LOB.HOGE_FILE_NAME%TYPE, arg2 IN T_TEST_LOB.HOGE_BLOB%TYPE, arg3 IN T_TEST_LOB.HOGE_CLOB%TYPE);

    /**
     * テーブル（FLOAT型）
     */
    PROCEDURE INSERT_TEST_FLOAT(arg IN FLOAT);

    /**
     * テーブル（MLSLABEL型）
     */
    PROCEDURE INSERT_TEST_MLSLABEL(arg IN MLSLABEL);

    /**
     * テーブル（RAW型）
     */
    PROCEDURE INSERT_TEST_RAW(arg IN RAW);

    /**
     * テーブル（NCHAR型）
     */
    PROCEDURE INSERT_TEST_NCHAR(arg IN NCHAR);

    /**
     * テーブル（NVARCHAR2型）
     */
    PROCEDURE INSERT_TEST_NVARCHAR2(arg IN NVARCHAR2);

    /**
     * テーブル（LONG型）
     */
    PROCEDURE INSERT_TEST_LONG(arg IN LONG);

    /**
     * テーブル（ROWID型）
     */
    PROCEDURE INSERT_TEST_ROWID(arg IN ROWID);

    /**
     * テーブル（BFILE型）
     */
    PROCEDURE INSERT_TEST_BFILE(arg IN BFILE);

    /**
     * テーブル（BINARY_FLOAT型）
     */
    PROCEDURE INSERT_TEST_BINARY_FLOAT(arg IN BINARY_FLOAT);

    /**
     * テーブル（BINARY_DOUBLE型）
     */
    PROCEDURE INSERT_TEST_BINARY_DOUBLE(arg IN BINARY_DOUBLE);

    /**
     * テーブル（XMLTYPE型）
     */
    PROCEDURE INSERT_TEST_XMLTYPE(arg IN SYS.XMLTYPE);

END;
/

CREATE OR REPLACE PACKAGE BODY INSERT_PKG
IS

    /**
     * データ登録（スカラー）
     */
    PROCEDURE INSERT_TEST_TABLE(arg1 IN T_TEST_TABLE.HOGE1%TYPE, arg2 IN T_TEST_TABLE.HOGE2%TYPE, arg3 IN T_TEST_TABLE.HOGE3%TYPE)
    IS
        seq NUMBER;
    BEGIN
        SELECT SEQ_TEST_TABLE.NEXTVAL INTO seq FROM DUAL;

        INSERT INTO T_TEST_TABLE VALUES (
             seq
            ,arg1
            ,arg2
            ,arg3
            ,SYSDATE
            ,SYSDATE
        );
    END;

    /**
     * 登録（引数なし）
     */
    PROCEDURE INSERT_TEST_TABLE
    IS
    BEGIN
        INSERT_TEST_TABLE('引数なし１', '引数なし２', '引数なし３');
    END;

    /**
     * オブジェクト型を登録
     */
    PROCEDURE INSERT_TEST_TABLE(obj IN TEST_OBJ)
    IS
    BEGIN
        INSERT_TEST_TABLE(obj.HOGE1, obj.HOGE2, obj.HOGE3);
    END;

    /**
     * 配列を登録
     */
    PROCEDURE INSERT_TEST_TABLE(arg IN TEST_VARRAY)
    IS
    BEGIN
        INSERT_TEST_TABLE(arg(1), arg(2), arg(3));
    END;

    /**
     * 配列を登録
     */
    PROCEDURE INSERT_TEST_TABLE(arg IN TEST_TABLE_TYPE)
    IS
    BEGIN
        INSERT_TEST_TABLE(arg(1), arg(2), arg(3));
    END;

    /**
     * 日付を登録
     */
    PROCEDURE INSERT_TEST_DATETIME(arg1 IN DATE, arg2 IN TIMESTAMP)
    IS
        seq NUMBER;
    BEGIN
        SELECT SEQ_TEST_DATETIME.NEXTVAL INTO seq FROM DUAL;

        INSERT INTO T_TEST_DATETIME VALUES (
             seq
            ,arg1
            ,arg2
        );
    END;

    /**
     * LOBを登録
     */
    PROCEDURE INSERT_TEST_LOB(arg1 IN T_TEST_LOB.HOGE_FILE_NAME%TYPE, arg2 IN T_TEST_LOB.HOGE_BLOB%TYPE, arg3 IN T_TEST_LOB.HOGE_CLOB%TYPE)
    IS
        seq NUMBER;
    BEGIN
        SELECT SEQ_TEST_LOB.NEXTVAL INTO seq FROM DUAL;

        INSERT INTO T_TEST_LOB VALUES (
             seq
            ,arg1
            ,arg2
            ,arg3
            ,SYSDATE
            ,SYSDATE
        );
    END;

    /**
     * テーブル（FLOAT型）
     */
    PROCEDURE INSERT_TEST_FLOAT(arg IN FLOAT)
    IS
        sSql VARCHAR2(1024) := '';
        seq NUMBER;
    BEGIN
        sSql := OTHER_PKG.CREATE_INSERT_OTHER_TYPE_SQL('FLOAT');
        SELECT SEQ_TEST_OTHER.NEXTVAL INTO seq FROM DUAL;        
        EXECUTE IMMEDIATE sSql USING seq, arg, SYSDATE, SYSDATE;
    END;

    /**
     * テーブル（MLSLABEL型）
     */
    PROCEDURE INSERT_TEST_MLSLABEL(arg IN MLSLABEL)
    IS
        sSql VARCHAR2(1024) := '';
        seq NUMBER;
    BEGIN
        sSql := OTHER_PKG.CREATE_INSERT_OTHER_TYPE_SQL('MLSLABEL');
        SELECT SEQ_TEST_OTHER.NEXTVAL INTO seq FROM DUAL;        
        EXECUTE IMMEDIATE sSql USING seq, arg, SYSDATE, SYSDATE;
    END;

    /**
     * テーブル（RAW型）
     */
    PROCEDURE INSERT_TEST_RAW(arg IN RAW)
    IS
        sSql VARCHAR2(1024) := '';
        seq NUMBER;
    BEGIN
        sSql := OTHER_PKG.CREATE_INSERT_OTHER_TYPE_SQL('RAW');
        SELECT SEQ_TEST_OTHER.NEXTVAL INTO seq FROM DUAL;        
        EXECUTE IMMEDIATE sSql USING seq, arg, SYSDATE, SYSDATE;
    END;

    /**
     * テーブル（NCHAR型）
     */
    PROCEDURE INSERT_TEST_NCHAR(arg IN NCHAR)
    IS
        sSql VARCHAR2(1024) := '';
        seq NUMBER;
    BEGIN
        sSql := OTHER_PKG.CREATE_INSERT_OTHER_TYPE_SQL('NCHAR');
        SELECT SEQ_TEST_OTHER.NEXTVAL INTO seq FROM DUAL;        
        EXECUTE IMMEDIATE sSql USING seq, arg, SYSDATE, SYSDATE;
    END;

    /**
     * テーブル（NVARCHAR2型）
     */
    PROCEDURE INSERT_TEST_NVARCHAR2(arg IN NVARCHAR2)
    IS
        sSql VARCHAR2(1024) := '';
        seq NUMBER;
    BEGIN
        sSql := OTHER_PKG.CREATE_INSERT_OTHER_TYPE_SQL('NVARCHAR2');
        SELECT SEQ_TEST_OTHER.NEXTVAL INTO seq FROM DUAL;        
        EXECUTE IMMEDIATE sSql USING seq, arg, SYSDATE, SYSDATE;
    END;

    /**
     * テーブル（LONG型）
     */
    PROCEDURE INSERT_TEST_LONG(arg IN LONG)
    IS
        sSql VARCHAR2(1024) := '';
        seq NUMBER;
    BEGIN
        sSql := OTHER_PKG.CREATE_INSERT_OTHER_TYPE_SQL('LONG');
        SELECT SEQ_TEST_OTHER.NEXTVAL INTO seq FROM DUAL;        
        EXECUTE IMMEDIATE sSql USING seq, arg, SYSDATE, SYSDATE;
    END;

    /**
     * テーブル（ROWID型）
     */
    PROCEDURE INSERT_TEST_ROWID(arg IN ROWID)
    IS
        sSql VARCHAR2(1024) := '';
        seq NUMBER;
    BEGIN
        sSql := OTHER_PKG.CREATE_INSERT_OTHER_TYPE_SQL('ROWID');
        SELECT SEQ_TEST_OTHER.NEXTVAL INTO seq FROM DUAL;        
        EXECUTE IMMEDIATE sSql USING seq, arg, SYSDATE, SYSDATE;
    END;

    /**
     * テーブル（BFILE型）
     */
    PROCEDURE INSERT_TEST_BFILE(arg IN BFILE)
    IS
        sSql VARCHAR2(1024) := '';
        seq NUMBER;
    BEGIN
        sSql := OTHER_PKG.CREATE_INSERT_OTHER_TYPE_SQL('BFILE');
        SELECT SEQ_TEST_OTHER.NEXTVAL INTO seq FROM DUAL;        
        EXECUTE IMMEDIATE sSql USING seq, arg, SYSDATE, SYSDATE;
    END;

    /**
     * テーブル（BINARY_FLOAT型）
     */
    PROCEDURE INSERT_TEST_BINARY_FLOAT(arg IN BINARY_FLOAT)
    IS
        sSql VARCHAR2(1024) := '';
        seq NUMBER;
    BEGIN
        sSql := OTHER_PKG.CREATE_INSERT_OTHER_TYPE_SQL('BINARY_FLOAT');
        SELECT SEQ_TEST_OTHER.NEXTVAL INTO seq FROM DUAL;        
        EXECUTE IMMEDIATE sSql USING seq, arg, SYSDATE, SYSDATE;
    END;

    /**
     * テーブル（BINARY_DOUBLE型）
     */
    PROCEDURE INSERT_TEST_BINARY_DOUBLE(arg IN BINARY_DOUBLE)
    IS
        sSql VARCHAR2(1024) := '';
        seq NUMBER;
    BEGIN
        sSql := OTHER_PKG.CREATE_INSERT_OTHER_TYPE_SQL('BINARY_DOUBLE');
        SELECT SEQ_TEST_OTHER.NEXTVAL INTO seq FROM DUAL;        
        EXECUTE IMMEDIATE sSql USING seq, arg, SYSDATE, SYSDATE;
    END;

    /**
     * テーブル（XMLTYPE型）
     */
    PROCEDURE INSERT_TEST_XMLTYPE(arg IN SYS.XMLTYPE)
    IS
        sSql VARCHAR2(1024) := '';
        seq NUMBER;
    BEGIN
        sSql := OTHER_PKG.CREATE_INSERT_OTHER_TYPE_SQL('XMLTYPE');
        SELECT SEQ_TEST_OTHER.NEXTVAL INTO seq FROM DUAL;        
        EXECUTE IMMEDIATE sSql USING seq, arg, SYSDATE, SYSDATE;
    END;

END;
/
