/*
 * 更新ストアド
 *
 * $Id: update.sql 14 2007-10-31 06:42:50Z nagashiba $
 */
CREATE OR REPLACE PACKAGE UPDATE_PKG
IS
    
    /**
     * オブジェクト型で更新
     */
    PROCEDURE UPDATE_TEST_TABLE(obj IN TEST_OBJ);

    /**
     * LOB & CLOBを更新
     */
    PROCEDURE UPDATE_TEST_LOB(arg1 IN T_TEST_LOB.ID%TYPE, arg2 IN T_TEST_LOB.HOGE_FILE_NAME%TYPE, arg3 IN T_TEST_LOB.HOGE_BLOB%TYPE, arg4 IN T_TEST_LOB.HOGE_CLOB%TYPE);
    
    /**
     * CLOBを更新
     */
    PROCEDURE UPDATE_TEST_CLOB(arg1 IN T_TEST_LOB.ID%TYPE, arg2 IN T_TEST_LOB.HOGE_CLOB%TYPE);

END;
/

CREATE OR REPLACE PACKAGE BODY UPDATE_PKG
IS
    
    /**
     * オブジェクト型で更新
     */
    PROCEDURE UPDATE_TEST_TABLE(obj IN TEST_OBJ)
    IS
        seq NUMBER;
    BEGIN
        UPDATE T_TEST_TABLE
       SET HOGE1 = obj.HOGE1, HOGE2 = obj.HOGE2, HOGE3 = obj.HOGE3, UPDATE_DATE = SYSDATE
         WHERE ID = obj.ID;
    END;

    /**
     * LOB & CLOBを更新
     */
    PROCEDURE UPDATE_TEST_LOB(arg1 IN T_TEST_LOB.ID%TYPE, arg2 IN T_TEST_LOB.HOGE_FILE_NAME%TYPE, arg3 IN T_TEST_LOB.HOGE_BLOB%TYPE, arg4 IN T_TEST_LOB.HOGE_CLOB%TYPE)
    IS
    BEGIN
        UPDATE T_TEST_LOB
           SET HOGE_FILE_NAME = arg2, HOGE_BLOB = arg3, HOGE_CLOB = arg4, UPDATE_DATE = SYSDATE
         WHERE ID = arg1;
    END;

    /**
     * CLOBを更新
     */
    PROCEDURE UPDATE_TEST_CLOB(arg1 IN T_TEST_LOB.ID%TYPE, arg2 IN T_TEST_LOB.HOGE_CLOB%TYPE)
    IS
    BEGIN
        UPDATE T_TEST_LOB
           SET HOGE_CLOB = arg2, UPDATE_DATE = SYSDATE
         WHERE ID = arg1;
    END;

END;
/
