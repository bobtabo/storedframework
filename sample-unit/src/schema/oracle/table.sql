/**
 * テーブル
 */
DROP TABLE TEST_TABLE
/
CREATE TABLE TEST_TABLE
(
    ID                             NUMBER(10,0) NOT NULL,
    HOGE1                          VARCHAR2(50),
    HOGE2                          VARCHAR2(50),
    HOGE3                          VARCHAR2(50),
    CREATE_DATE                    DATE,
    UPDATE_DATE                    DATE,
    CONSTRAINT PK_TEST_TABLE PRIMARY KEY (ID) USING INDEX
)
/

/**
 * テーブル（BLOB用）
 */
 DROP TABLE TEST_BLOB
 /
CREATE TABLE TEST_BLOB
(
    ID                             NUMBER(5,0) NOT NULL,
    HOGE_LOB                       BLOB,
    CREATE_DATE                    DATE,
    UPDATE_DATE                    DATE,
    CONSTRAINT PK_TEST_BLOB PRIMARY KEY (ID) USING INDEX
)
/

/**
 * テーブル（CLOB用）
 */
DROP TABLE TEST_CLOB
/
CREATE TABLE TEST_CLOB
(
    ID                             NUMBER(5,0) NOT NULL,
    HOGE_LOB                       CLOB,
    CREATE_DATE                    DATE,
    UPDATE_DATE                    DATE,
    CONSTRAINT PK_TEST_CLOB PRIMARY KEY (ID) USING INDEX
)
/

/**
 * テーブル（日付用）
 */
DROP TABLE TEST_DATETIME
/
CREATE TABLE TEST_DATETIME
(
    ID                             NUMBER(5,0) NOT NULL,
    HOGE_DATE                      DATE,
    HOGE_STAMP                     TIMESTAMP(6),
    CONSTRAINT PK_TEST_DATETIME PRIMARY KEY (ID) USING INDEX
)
/
