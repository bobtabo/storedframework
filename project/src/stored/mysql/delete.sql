##############################################
# 削除ストアド
# 
#  $Id: delete.sql 14 2007-10-31 06:42:50Z nagashiba $
##############################################

#---------------------------------------------
#  
#---------------------------------------------
CREATE PROCEDURE `test_delete_lob`(IN arg INT)
BEGIN

    DELETE FROM T_TEST_LOB WHERE ID = $1;

END;

#---------------------------------------------
#  
#---------------------------------------------
CREATE PROCEDURE `test_delete_proc`(IN arg INT)
BEGIN

    DELETE FROM T_TEST_TABLE WHERE ID = $1;

END;
