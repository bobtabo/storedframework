CREATE PROCEDURE `insert_test_table`(IN arg1 VARCHAR(50), IN arg2 VARCHAR(50), IN arg3 VARCHAR(50), OUT arg4 INT)
BEGIN

    insert into t_test_table (
         hoge1
        ,hoge2
        ,hoge3
        ,create_date
        ,update_date
    ) values (
         arg1
        ,arg2
        ,arg3
        ,now()
        ,now()
    );

    select count(*) into arg4 from t_test_table;

END;

CREATE PROCEDURE `insert_test_lob`(IN arg1 BLOB, IN arg2 TEXT)
BEGIN

    insert into t_test_lob (
         hoge_blob
        ,hoge_clob
        ,create_date
        ,update_date
    ) values (
         arg1
        ,arg2
        ,now()
        ,now()
    );

END;

CREATE FUNCTION `find_sysdate` () RETURNS TIMESTAMP
BEGIN

    return now();

END;

