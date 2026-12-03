/**
 * テーブル
 */
DROP TABLE T_TEST_TABLE
/
CREATE TABLE T_TEST_TABLE
(
    ID                             NUMBER(10,0) NOT NULL,
    HOGE1                          VARCHAR2(50),
    HOGE2                          VARCHAR2(50),
    HOGE3                          VARCHAR2(50),
    CREATE_DATE                    TIMESTAMP(6),
    UPDATE_DATE                    TIMESTAMP(6),
    CONSTRAINT PK_TEST_TABLE PRIMARY KEY (ID) USING INDEX
)
/

/**
 * テーブル（LOB用）
 */
DROP TABLE T_TEST_LOB
 /
CREATE TABLE T_TEST_LOB
(
    ID                             NUMBER(5,0) NOT NULL,
    HOGE_FILE_NAME                 VARCHAR2(100),
    HOGE_BLOB                      BLOB,
    HOGE_CLOB                      CLOB,
    CREATE_DATE                    TIMESTAMP(6),
    UPDATE_DATE                    TIMESTAMP(6),
    CONSTRAINT PK_TEST_LOB PRIMARY KEY (ID) USING INDEX
)
/

/**
 * テーブル（日付用）
 */
DROP TABLE T_TEST_DATETIME
/
CREATE TABLE T_TEST_DATETIME
(
    ID                             NUMBER(5,0) NOT NULL,
    HOGE_DATE                      DATE,
    HOGE_STAMP                     TIMESTAMP(6),
    CONSTRAINT PK_TEST_DATETIME PRIMARY KEY (ID) USING INDEX
)
/

/**
 * テーブル（FLOAT型）
 */
DROP TABLE T_TEST_FLOAT
/
CREATE TABLE T_TEST_FLOAT
(
    ID                             NUMBER(6,0) NOT NULL,
    HOGE                           FLOAT(126),
    CREATE_DATE                    TIMESTAMP(6),
    UPDATE_DATE                    TIMESTAMP(6),
    CONSTRAINT PK_TEST_FLOAT PRIMARY KEY (ID) USING INDEX
)
/

/**
 * テーブル（MLSLABEL型）
 */
DROP TABLE T_TEST_MLSLABEL
/
CREATE TABLE T_TEST_MLSLABEL
(
    ID                             NUMBER(6,0) NOT NULL,
    HOGE                           MLSLABEL,
    CREATE_DATE                    TIMESTAMP(6),
    UPDATE_DATE                    TIMESTAMP(6),
    CONSTRAINT PK_TEST_MLSLABEL PRIMARY KEY (ID) USING INDEX
)
/

/**
 * テーブル（RAW型）
 */
DROP TABLE T_TEST_RAW
/
CREATE TABLE T_TEST_RAW
(
    ID                             NUMBER(6,0) NOT NULL,
    HOGE                           RAW(100),
    CREATE_DATE                    TIMESTAMP(6),
    UPDATE_DATE                    TIMESTAMP(6),
    CONSTRAINT PK_TEST_RAW PRIMARY KEY (ID) USING INDEX
)
/

/**
 * テーブル（NCHAR型）
 */
DROP TABLE T_TEST_NCHAR
/
CREATE TABLE T_TEST_NCHAR
(
    ID                             NUMBER(6,0) NOT NULL,
    HOGE                           NCHAR(128),
    CREATE_DATE                    TIMESTAMP(6),
    UPDATE_DATE                    TIMESTAMP(6),
    CONSTRAINT PK_TEST_NCHAR PRIMARY KEY (ID) USING INDEX
)
/

/**
 * テーブル（NVARCHAR2型）
 */
DROP TABLE T_TEST_NVARCHAR2
/
CREATE TABLE T_TEST_NVARCHAR2
(
    ID                             NUMBER(6,0) NOT NULL,
    HOGE                           NVARCHAR2(256),
    CREATE_DATE                    TIMESTAMP(6),
    UPDATE_DATE                    TIMESTAMP(6),
    CONSTRAINT PK_TEST_NVARCHAR2 PRIMARY KEY (ID) USING INDEX
)
/

/**
 * テーブル（LONG型）
 */
DROP TABLE T_TEST_LONG
/
CREATE TABLE T_TEST_LONG
(
    ID                             NUMBER(6,0) NOT NULL,
    HOGE                           LONG,
    CREATE_DATE                    TIMESTAMP(6),
    UPDATE_DATE                    TIMESTAMP(6),
    CONSTRAINT PK_TEST_LONG PRIMARY KEY (ID) USING INDEX
)
/

/**
 * テーブル（ROWID型）
 */
DROP TABLE T_TEST_ROWID
/
CREATE TABLE T_TEST_ROWID
(
    ID                             NUMBER(6,0) NOT NULL,
    HOGE                           ROWID,
    CREATE_DATE                    TIMESTAMP(6),
    UPDATE_DATE                    TIMESTAMP(6),
    CONSTRAINT PK_TEST_ROWID PRIMARY KEY (ID) USING INDEX
)
/

/**
 * テーブル（BFILE型）
 */
DROP TABLE T_TEST_BFILE
/
CREATE TABLE T_TEST_BFILE
(
    ID                             NUMBER(6,0) NOT NULL,
    HOGE                           BFILE,
    CREATE_DATE                    TIMESTAMP(6),
    UPDATE_DATE                    TIMESTAMP(6),
    CONSTRAINT PK_TEST_BFILE PRIMARY KEY (ID) USING INDEX
)
/

/**
 * テーブル（BINARY_FLOAT型）
 */
DROP TABLE T_TEST_BINARY_FLOAT
/
CREATE TABLE T_TEST_BINARY_FLOAT
(
    ID                             NUMBER(6,0) NOT NULL,
    HOGE                           BINARY_FLOAT,
    CREATE_DATE                    TIMESTAMP(6),
    UPDATE_DATE                    TIMESTAMP(6),
    CONSTRAINT PK_TEST_BINARY_FLOAT PRIMARY KEY (ID) USING INDEX
)
/

/**
 * テーブル（BINARY_DOUBLE型）
 */
DROP TABLE T_TEST_BINARY_DOUBLE
/
CREATE TABLE T_TEST_BINARY_DOUBLE
(
    ID                             NUMBER(6,0) NOT NULL,
    HOGE                           BINARY_DOUBLE,
    CREATE_DATE                    TIMESTAMP(6),
    UPDATE_DATE                    TIMESTAMP(6),
    CONSTRAINT PK_TEST_BINARY_DOUBLE PRIMARY KEY (ID) USING INDEX
)
/

/**
 * テーブル（XMLTYPE型）
 */
DROP TABLE T_TEST_XMLTYPE
/
CREATE TABLE T_TEST_XMLTYPE
(
    ID                             NUMBER(6,0) NOT NULL,
    HOGE                           SYS.XMLTYPE,
    CREATE_DATE                    TIMESTAMP(6),
    UPDATE_DATE                    TIMESTAMP(6),
    CONSTRAINT PK_TEST_XMLTYPE PRIMARY KEY (ID) USING INDEX
)
/

/**
 * シーケンス
 */
DROP SEQUENCE SEQ_TEST_TABLE
/
CREATE SEQUENCE SEQ_TEST_TABLE
INCREMENT BY 1
START WITH 1
NOMAXVALUE
NOMINVALUE
NOCYCLE 
CACHE 20
NOORDER 
/

/**
 * LOBシーケンス
 */
DROP SEQUENCE SEQ_TEST_LOB
/
CREATE SEQUENCE SEQ_TEST_LOB
INCREMENT BY 1
START WITH 1
NOMAXVALUE
NOMINVALUE
NOCYCLE 
CACHE 20
NOORDER 
/

/**
 * LOBシーケンス
 */
DROP SEQUENCE SEQ_TEST_DATETIME
/
CREATE SEQUENCE SEQ_TEST_DATETIME
INCREMENT BY 1
START WITH 1
NOMAXVALUE
NOMINVALUE
NOCYCLE 
CACHE 20
NOORDER 
/

/**
 * その他データ型シーケンス
 */
DROP SEQUENCE SEQ_TEST_OTHER
/
CREATE SEQUENCE SEQ_TEST_OTHER
INCREMENT BY 1
START WITH 1
NOMAXVALUE
NOMINVALUE
NOCYCLE 
CACHE 20
NOORDER 
/

/**
 * オブジェクト型
 */
CREATE OR REPLACE TYPE TEST_OBJ AS OBJECT (

     ID     NUMBER(5,0)
	,HOGE1  VARCHAR2(50)
    ,HOGE2  VARCHAR2(50)
    ,HOGE3  VARCHAR2(50)

    ,CONSTRUCTOR FUNCTION TEST_OBJ RETURN SELF AS RESULT
)
/

/**
 * オブジェクト型 BODY
 */
CREATE OR REPLACE TYPE BODY TEST_OBJ AS 

    CONSTRUCTOR FUNCTION TEST_OBJ RETURN SELF AS RESULT
    AS
    BEGIN
        RETURN;
    END;

END;
/

/**
 * 配列型
 */
CREATE OR REPLACE TYPE TEST_VARRAY AS VARRAY(3) OF VARCHAR2(50)
/

/**
 * テーブル型
 */
CREATE OR REPLACE TYPE TEST_TABLE_TYPE AS TABLE OF VARCHAR2(50)
/
