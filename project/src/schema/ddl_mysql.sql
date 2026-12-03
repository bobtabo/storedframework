##############################################
# スキーマ定義
#
# $Id: ddl_mysql.sql 14 2007-10-31 06:42:50Z nagashiba $
##############################################

#----------------------------
# テスト用テーブル
#----------------------------
CREATE TABLE `t_test_table` (
  `no_id` int(20) NOT NULL auto_increment,
  `vc_name` varchar(32) default NULL,
  `no_price` int(8) default NULL,
  PRIMARY KEY  (`no_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='InnoDB free: 4096 kB';

#----------------------------
# LOBテスト用テーブル
#----------------------------
CREATE TABLE `t_test_lob` (
  `id` INTEGER UNSIGNED NOT NULL AUTO_INCREMENT,
  `hoge_file_name` varchar(100) DEFAULT NULL,
  `hoge_blob` BLOB,
  `hoge_clob` TEXT,
  `create_date` TIMESTAMP,
  `update_date` TIMESTAMP,
  PRIMARY KEY (`id`)
)
ENGINE = InnoDB DEFAULT CHARSET=utf8 COMMENT='InnoDB free: 4096 kB';

#----------------------------
# 日付テスト用テーブル
#----------------------------
CREATE TABLE `t_test_datetime` (
  `id` INTEGER UNSIGNED NOT NULL AUTO_INCREMENT,
  `hoge_date` DATE,
  `hoge_stamp` TIMESTAMP,
  `create_date` TIMESTAMP,
  `update_date` TIMESTAMP,
  PRIMARY KEY (`id`)
)
ENGINE = InnoDB DEFAULT CHARSET=utf8 COMMENT='InnoDB free: 4096 kB';
