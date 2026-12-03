#----------------------------------
# Table structure for t_test_table
#----------------------------------
CREATE TABLE `t_test_table` (
  `id` int(20) NOT NULL auto_increment,
  `hoge1` varchar(50) default NULL,
  `hoge2` varchar(50) default NULL,
  `hoge3` varchar(50) default NULL,
  `create_date` TIMESTAMP,
  `update_date` TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='InnoDB free: 4096 kB';

#----------------------------------
# Table structure for t_test_lob
#----------------------------------
CREATE TABLE `test`.`t_test_lob` (
  `id` INTEGER UNSIGNED NOT NULL AUTO_INCREMENT,
  `hoge_blob` BLOB,
  `hoge_clob` TEXT,
  `create_date` TIMESTAMP,
  `update_date` TIMESTAMP,
  PRIMARY KEY (`id`)
)
ENGINE = InnoDB DEFAULT CHARSET=utf8 COMMENT='InnoDB free: 4096 kB';
