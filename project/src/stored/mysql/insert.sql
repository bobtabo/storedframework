##############################################
# 登録ストアド
#
# $Id: insert.sql 14 2007-10-31 06:42:50Z nagashiba $
##############################################

#---------------------------------------------
#  
#---------------------------------------------
#CREATE PROCEDURE `insert_test_array`(IN args VARCHAR[])
#begin
#    call insert_test_table($1[1], $1[2], $1[3]);
#end;

#---------------------------------------------
#  
#---------------------------------------------
CREATE PROCEDURE `insert_test_lob`(IN hoge1 VARCHAR(100), IN hoge2 BLOB, IN hoge3 TEXT)
BEGIN

	INSERT INTO t_test_lob VALUES (
		 $1
		,$2
		,$3
		,now()
		,now()
	);

END;

#---------------------------------------------
#  
#---------------------------------------------
CREATE PROCEDURE `insert_test_table`(IN hoge1 VARCHAR(50), IN hoge2 VARCHAR(50), IN hoge3 VARCHAR(50))
BEGIN

	INSERT INTO t_test_table VALUES (
		 $1
		,$2
		,$3
		,now()
		,now()
	);
	
END;

#---------------------------------------------
#  
#---------------------------------------------
CREATE PROCEDURE `insert_test_table2`()
begin

    insert into t_test_table values (
         '引数なし１'
        ,'引数なし２'
        ,'引数なし３'
        ,now()
        ,now()
    );

end;

#---------------------------------------------
#  
#---------------------------------------------
CREATE PROCEDURE `test_insert_datetime`(IN arg1 DATE, IN arg2 TIMESTAMP)
BEGIN
    INSERT INTO t_test_datetime VALUES (
         arg1
        ,arg2
    );
END;

#---------------------------------------------
#  
#---------------------------------------------
CREATE PROCEDURE `test_insert_lob`(IN arg1 VARCHAR(100), IN arg2 BLOB, IN arg3 TEXT)
BEGIN
    INSERT INTO T_TEST_LOB VALUES (
         $1
        ,$2
        ,$3
        ,now()
        ,now()
    );
END;

#---------------------------------------------
#  
#---------------------------------------------
#CREATE PROCEDURE `test_insert_varray`(IN args VARCHAR[])
#BEGIN
#    INSERT INTO t_test_table VALUES (
#         $1[1]
#        ,$1[2]
#        ,$1[3]
#        ,now()
#        ,now()
#    );
#END;

#---------------------------------------------
#  
#---------------------------------------------
CREATE PROCEDURE `test_insert_type`(IN args "TEST_OBJ")
BEGIN
	call insert_test_table(obj.HOGE1, obj.HOGE2, obj.HOGE3);
END;
