/*
 * 検索ストアド
 *
 * $Id: select.sql 78 2007-11-06 06:40:27Z nagashiba $
 */
CREATE OR REPLACE PACKAGE SELECT_PKG
IS

    /** 参照型カーソル */
    TYPE REF_CUR_TYPE IS REF CURSOR;
    
    /**
     * カーソルを取得
     */
    PROCEDURE FIND_TEST_TABLE(ref_cur OUT REF_CUR_TYPE, obj IN TEST_OBJ);
    
    /**
     * カーソルを取得
     */
    PROCEDURE FIND_TEST_TABLE(ref_cur OUT REF_CUR_TYPE, arg IN TEST_VARRAY);
    
    /**
     * カーソルを取得
     */
    PROCEDURE FIND_TEST_TABLE(ref_cur OUT REF_CUR_TYPE, arg IN TEST_TABLE_TYPE);
    
    /**
     * カーソルを取得
     */
    PROCEDURE FIND_TEST_TABLE(ref_cur OUT REF_CUR_TYPE, arg1 IN T_TEST_TABLE.HOGE1%TYPE, arg2 IN T_TEST_TABLE.HOGE2%TYPE, arg3 IN T_TEST_TABLE.HOGE3%TYPE);

    /**
     * カーソルを取得
     */
    FUNCTION FIND_TEST_TABLE_FUNC(obj IN TEST_OBJ) RETURN REF_CUR_TYPE;

    /**
     * LOBを検索
     */
    PROCEDURE FIND_TEST_LOB(ref_cur OUT REF_CUR_TYPE, arg1 IN T_TEST_LOB.ID%TYPE, arg2 IN T_TEST_LOB.HOGE_FILE_NAME%TYPE);

    /**
     * テーブル（FLOAT型）
     */
    PROCEDURE FIND_TEST_FLOAT(ref_cur OUT REF_CUR_TYPE, id IN NUMBER, arg IN FLOAT);

    /**
     * テーブル（MLSLABEL型）
     */
    PROCEDURE FIND_TEST_MLSLABEL(ref_cur OUT REF_CUR_TYPE, id IN NUMBER, arg IN MLSLABEL);

    /**
     * テーブル（RAW型）
     */
    PROCEDURE FIND_TEST_RAW(ref_cur OUT REF_CUR_TYPE, id IN NUMBER, arg IN RAW);

    /**
     * テーブル（NCHAR型）
     */
    PROCEDURE FIND_TEST_NCHAR(ref_cur OUT REF_CUR_TYPE, id IN NUMBER, arg IN NCHAR);

    /**
     * テーブル（NVARCHAR2型）
     */
    PROCEDURE FIND_TEST_NVARCHAR2(ref_cur OUT REF_CUR_TYPE, id IN NUMBER, arg IN NVARCHAR2);

    /**
     * テーブル（LONG型）
     */
    PROCEDURE FIND_TEST_LONG(ref_cur OUT REF_CUR_TYPE, id IN NUMBER, arg IN LONG);

    /**
     * テーブル（ROWID型）
     */
    PROCEDURE FIND_TEST_ROWID(ref_cur OUT REF_CUR_TYPE, id IN NUMBER, arg IN ROWID);

    /**
     * テーブル（BFILE型）
     */
    PROCEDURE FIND_TEST_BFILE(ref_cur OUT REF_CUR_TYPE, id IN NUMBER, arg IN BFILE);

    /**
     * テーブル（BINARY_FLOAT型）
     */
    PROCEDURE FIND_TEST_BINARY_FLOAT(ref_cur OUT REF_CUR_TYPE, id IN NUMBER, arg IN BINARY_FLOAT);

    /**
     * テーブル（BINARY_DOUBLE型）
     */
    PROCEDURE FIND_TEST_BINARY_DOUBLE(ref_cur OUT REF_CUR_TYPE, id IN NUMBER, arg IN BINARY_DOUBLE);

    /**
     * テーブル（XMLTYPE型）
     */
    PROCEDURE FIND_TEST_XMLTYPE(ref_cur OUT REF_CUR_TYPE, id IN NUMBER, arg IN SYS.XMLTYPE);

END;
/

CREATE OR REPLACE PACKAGE BODY SELECT_PKG
IS
    
    /**
     * カーソルを取得
     */
    PROCEDURE FIND_TEST_TABLE(ref_cur OUT REF_CUR_TYPE, obj IN TEST_OBJ)
    IS
        sSql VARCHAR2(1024) := '';

    	w_hoge1 T_TEST_TABLE.HOGE1%TYPE := obj.HOGE1;
    	w_hoge2 T_TEST_TABLE.HOGE2%TYPE := obj.HOGE2;
    	w_hoge3 T_TEST_TABLE.HOGE3%TYPE := obj.HOGE3;
	BEGIN
		sSql := OTHER_PKG.CREATE_FIND_SQL(w_hoge1, w_hoge2, w_hoge3);
        OPEN ref_cur FOR sSql USING w_hoge1, w_hoge2, w_hoge3;
    END;
    
    /**
     * カーソルを取得
     */
    PROCEDURE FIND_TEST_TABLE(ref_cur OUT REF_CUR_TYPE, arg IN TEST_VARRAY)
    IS
    	obj TEST_OBJ;
    BEGIN
    	obj := TEST_OBJ();
        obj.HOGE1 := arg(1);
        obj.HOGE2 := arg(2);
        obj.HOGE3 := arg(3);
    	FIND_TEST_TABLE(ref_cur, obj);
    END;
    
    /**
     * カーソルを取得
     */
    PROCEDURE FIND_TEST_TABLE(ref_cur OUT REF_CUR_TYPE, arg IN TEST_TABLE_TYPE)
    IS
    	obj TEST_OBJ;
    BEGIN
    	obj := TEST_OBJ();
        obj.HOGE1 := arg(1);
        obj.HOGE2 := arg(2);
        obj.HOGE3 := arg(3);
    	FIND_TEST_TABLE(ref_cur, obj);
    END;
    
    /**
     * カーソルを取得
     */
    PROCEDURE FIND_TEST_TABLE(ref_cur OUT REF_CUR_TYPE, arg1 IN T_TEST_TABLE.HOGE1%TYPE, arg2 IN T_TEST_TABLE.HOGE2%TYPE, arg3 IN T_TEST_TABLE.HOGE3%TYPE)
    IS
    	obj TEST_OBJ;
    BEGIN
    	obj := TEST_OBJ();
        obj.HOGE1 := arg1;
        obj.HOGE2 := arg2;
        obj.HOGE3 := arg3;
    	FIND_TEST_TABLE(ref_cur, obj);
    END;

    /**
     * カーソルを取得
     */
    FUNCTION FIND_TEST_TABLE_FUNC(obj IN TEST_OBJ) RETURN REF_CUR_TYPE
    IS
        ref_cur REF_CUR_TYPE;
        sSql VARCHAR2(1024) := '';

    	w_hoge1 T_TEST_TABLE.HOGE1%TYPE := obj.HOGE1;
    	w_hoge2 T_TEST_TABLE.HOGE2%TYPE := obj.HOGE2;
    	w_hoge3 T_TEST_TABLE.HOGE3%TYPE := obj.HOGE3;
	BEGIN
		sSql := OTHER_PKG.CREATE_FIND_SQL(w_hoge1, w_hoge2, w_hoge3);
        OPEN ref_cur FOR sSql USING w_hoge1, w_hoge2, w_hoge3;
        RETURN ref_cur;
    END;

    /**
     * LOBを検索
     */
    PROCEDURE FIND_TEST_LOB(ref_cur OUT REF_CUR_TYPE, arg1 IN T_TEST_LOB.ID%TYPE, arg2 IN T_TEST_LOB.HOGE_FILE_NAME%TYPE)
    IS
        sSql VARCHAR2(1024) := '';

        w_id   T_TEST_LOB.ID%TYPE := arg1;
        w_name T_TEST_LOB.HOGE_FILE_NAME%TYPE := arg2;
    BEGIN
	sSql := OTHER_PKG.CREATE_FIND_LOB_SQL(w_id, w_name);
        OPEN ref_cur FOR sSql USING w_id, w_name;
    END;

    /**
     * テーブル（FLOAT型）
     */
    PROCEDURE FIND_TEST_FLOAT(ref_cur OUT REF_CUR_TYPE, id IN NUMBER, arg IN FLOAT)
    IS
        sSql VARCHAR2(1024) := '';
    BEGIN
	    sSql := OTHER_PKG.CREATE_FIND_OTHER_TYPE_SQL(id, 'FLOAT');
        OPEN ref_cur FOR sSql USING id;
    END;
    
    /**
     * テーブル（MLSLABEL型）
     */
    PROCEDURE FIND_TEST_MLSLABEL(ref_cur OUT REF_CUR_TYPE, id IN NUMBER, arg IN MLSLABEL)
    IS
        sSql VARCHAR2(1024) := '';
    BEGIN
	    sSql := OTHER_PKG.CREATE_FIND_OTHER_TYPE_SQL(id, 'MLSLABEL');
        OPEN ref_cur FOR sSql USING id;
    END;

    /**
     * テーブル（RAW型）
     */
    PROCEDURE FIND_TEST_RAW(ref_cur OUT REF_CUR_TYPE, id IN NUMBER, arg IN RAW)
    IS
        sSql VARCHAR2(1024) := '';
    BEGIN
	    sSql := OTHER_PKG.CREATE_FIND_OTHER_TYPE_SQL(id, 'RAW');
        OPEN ref_cur FOR sSql USING id;
    END;

    /**
     * テーブル（NCHAR型）
     */
    PROCEDURE FIND_TEST_NCHAR(ref_cur OUT REF_CUR_TYPE, id IN NUMBER, arg IN NCHAR)
    IS
        sSql VARCHAR2(1024) := '';
    BEGIN
	    sSql := OTHER_PKG.CREATE_FIND_OTHER_TYPE_SQL(id, 'NCHAR');
        OPEN ref_cur FOR sSql USING id;
    END;

    /**
     * テーブル（NVARCHAR2型）
     */
    PROCEDURE FIND_TEST_NVARCHAR2(ref_cur OUT REF_CUR_TYPE, id IN NUMBER, arg IN NVARCHAR2)
    IS
        sSql VARCHAR2(1024) := '';
    BEGIN
	    sSql := OTHER_PKG.CREATE_FIND_OTHER_TYPE_SQL(id, 'NVARCHAR2');
        OPEN ref_cur FOR sSql USING id;
    END;

    /**
     * テーブル（LONG型）
     */
    PROCEDURE FIND_TEST_LONG(ref_cur OUT REF_CUR_TYPE, id IN NUMBER, arg IN LONG)
    IS
        sSql VARCHAR2(1024) := '';
    BEGIN
	    sSql := OTHER_PKG.CREATE_FIND_OTHER_TYPE_SQL(id, 'LONG');
        OPEN ref_cur FOR sSql USING id;
    END;

    /**
     * テーブル（ROWID型）
     */
    PROCEDURE FIND_TEST_ROWID(ref_cur OUT REF_CUR_TYPE, id IN NUMBER, arg IN ROWID)
    IS
        sSql VARCHAR2(1024) := '';
    BEGIN
	    sSql := OTHER_PKG.CREATE_FIND_OTHER_TYPE_SQL(id, 'ROWID');
        OPEN ref_cur FOR sSql USING id;
    END;

    /**
     * テーブル（BFILE型）
     */
    PROCEDURE FIND_TEST_BFILE(ref_cur OUT REF_CUR_TYPE, id IN NUMBER, arg IN BFILE)
    IS
        sSql VARCHAR2(1024) := '';
    BEGIN
	    sSql := OTHER_PKG.CREATE_FIND_OTHER_TYPE_SQL(id, 'BFILE');
        OPEN ref_cur FOR sSql USING id;
    END;

    /**
     * テーブル（BINARY_FLOAT型）
     */
    PROCEDURE FIND_TEST_BINARY_FLOAT(ref_cur OUT REF_CUR_TYPE, id IN NUMBER, arg IN BINARY_FLOAT)
    IS
        sSql VARCHAR2(1024) := '';
    BEGIN
	    sSql := OTHER_PKG.CREATE_FIND_OTHER_TYPE_SQL(id, 'BINARY_FLOAT');
        OPEN ref_cur FOR sSql USING id;
    END;

    /**
     * テーブル（BINARY_DOUBLE型）
     */
    PROCEDURE FIND_TEST_BINARY_DOUBLE(ref_cur OUT REF_CUR_TYPE, id IN NUMBER, arg IN BINARY_DOUBLE)
    IS
        sSql VARCHAR2(1024) := '';
    BEGIN
	    sSql := OTHER_PKG.CREATE_FIND_OTHER_TYPE_SQL(id, 'BINARY_DOUBLE');
        OPEN ref_cur FOR sSql USING id;
    END;

    /**
     * テーブル（XMLTYPE型）
     */
    PROCEDURE FIND_TEST_XMLTYPE(ref_cur OUT REF_CUR_TYPE, id IN NUMBER, arg IN SYS.XMLTYPE)
    IS
        sSql VARCHAR2(1024) := '';
    BEGIN
	    sSql := OTHER_PKG.CREATE_FIND_OTHER_TYPE_SQL(id, 'XMLTYPE');
        OPEN ref_cur FOR sSql USING id;
    END;

END;
/
