/*
 * 削除ストアド
 *
 * $Id: delete.sql 14 2007-10-31 06:42:50Z nagashiba $
 */
CREATE OR REPLACE PACKAGE DELETE_PKG
IS

    /**
     * 削除
     */
    PROCEDURE DELETE_TEST_TABLE(arg IN T_TEST_TABLE.ID%TYPE);
    
    /**
     * LOBを削除
     */
    PROCEDURE DELETE_TEST_LOB(arg IN T_TEST_LOB.ID%TYPE);

END;
/

CREATE OR REPLACE PACKAGE BODY DELETE_PKG
IS

    /**
     * 削除
     */
    PROCEDURE DELETE_TEST_TABLE(arg IN T_TEST_TABLE.ID%TYPE)
    IS
    BEGIN
        DELETE FROM T_TEST_TABLE WHERE ID = arg;
    END;

    /**
     * LOBを削除
     */
    PROCEDURE DELETE_TEST_LOB(arg IN T_TEST_LOB.ID%TYPE)
    IS
    BEGIN
        DELETE FROM T_TEST_LOB WHERE ID = arg;
    END;

END;
/
