-- --------------------------------------------------------
-- 主机:                           127.0.0.1
-- 服务器版本:                        5.7.26 - MySQL Community Server (GPL)
-- 服务器操作系统:                      Win64
-- HeidiSQL 版本:                  9.5.0.5196
-- --------------------------------------------------------

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET NAMES utf8 */;
/*!50503 SET NAMES utf8mb4 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;


-- 导出 iotserver 的数据库结构
DROP DATABASE IF EXISTS `iotserver`;
CREATE DATABASE IF NOT EXISTS `iotserver` /*!40100 DEFAULT CHARACTER SET utf8mb4 */;
USE `iotserver`;

-- 导出  表 iotserver.tbl_category 结构
DROP TABLE IF EXISTS `tbl_category`;
CREATE TABLE IF NOT EXISTS `tbl_category` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `category` varchar(50) NOT NULL COMMENT '设备类型',
  `pin` int(11) NOT NULL COMMENT '设备引脚',
  PRIMARY KEY (`id`),
  UNIQUE KEY `category` (`category`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COMMENT='表结构和数据都不能改，和Python硬件绑定';

-- 正在导出表  iotserver.tbl_category 的数据：~4 rows (大约)
/*!40000 ALTER TABLE `tbl_category` DISABLE KEYS */;
REPLACE INTO `tbl_category` (`id`, `category`, `pin`) VALUES
	(1, '大棚顶棚', 19),
	(2, '排风机', 21),
	(3, '补光灯', 20),
	(4, '水肥机', 16);
/*!40000 ALTER TABLE `tbl_category` ENABLE KEYS */;

-- 导出  表 iotserver.tbl_city 结构
DROP TABLE IF EXISTS `tbl_city`;
CREATE TABLE IF NOT EXISTS `tbl_city` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `city` varchar(50) NOT NULL COMMENT '行政区',
  `address` text NOT NULL COMMENT '具体地址',
  PRIMARY KEY (`id`),
  UNIQUE KEY `city` (`city`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4;

-- 正在导出表  iotserver.tbl_city 的数据：~3 rows (大约)
/*!40000 ALTER TABLE `tbl_city` DISABLE KEYS */;
REPLACE INTO `tbl_city` (`id`, `city`, `address`) VALUES
	(1, '北京1区', '在北京昌平'),
	(3, '青岛2区', '在青岛市北'),
	(4, '上海3区', '在上海外滩');
/*!40000 ALTER TABLE `tbl_city` ENABLE KEYS */;

-- 导出  表 iotserver.tbl_datadict 结构
DROP TABLE IF EXISTS `tbl_datadict`;
CREATE TABLE IF NOT EXISTS `tbl_datadict` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `mykey` varchar(50) NOT NULL,
  `value` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `mykey` (`mykey`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4;

-- 正在导出表  iotserver.tbl_datadict 的数据：~4 rows (大约)
/*!40000 ALTER TABLE `tbl_datadict` DISABLE KEYS */;
REPLACE INTO `tbl_datadict` (`id`, `mykey`, `value`) VALUES
	(1, 'data', '虚拟大棚-白天/强光-土壤湿润-(23℃,36%)-[已关闭,已关闭,已关闭,已关闭]-自动关灯-1758766009388-http://127.0.0.1:5000'),
	(5, '虚拟大棚(设备模拟)', '{"光照强度":"白天/强光","土壤情况":"土壤干燥","大棚室温":"16℃","空气湿度":"62%","大棚顶棚":"已关闭","水肥机":"已关闭","补光灯":"已打开","排风机":"已关闭","自动手动":"自动开灯","更新时间":"10:51:00","devip":"http://127.0.0.1:5000"}'),
	(7, 'ogp9owha', '{"temperature":"29","humidity":"40","soilHumidity":"土壤干燥","sunLight":"白天/强光","timestamp":"25日 16:21:37","clientid":"ogp9owha"}'),
	(8, '青岛大棚(真实)', '{"光照强度":"白天/强光","土壤情况":"土壤干燥","大棚室温":"20℃","空气湿度":"28%","大棚顶棚":"已关闭","水肥机":"已关闭","补光灯":"已关闭","排风机":"已关闭","自动手动":"手动控灯","更新时间":"09:16:06","devip":"http://192.168.137.251:8081"}');
/*!40000 ALTER TABLE `tbl_datadict` ENABLE KEYS */;

-- 导出  表 iotserver.tbl_device 结构
DROP TABLE IF EXISTS `tbl_device`;
CREATE TABLE IF NOT EXISTS `tbl_device` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `device` varchar(50) NOT NULL COMMENT '设备名称',
  `idcard` varchar(50) NOT NULL COMMENT '设备唯一标识',
  `cid` int(11) NOT NULL COMMENT '设备类型',
  `pid` int(11) NOT NULL COMMENT '所属产品',
  `ctime` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建日期',
  PRIMARY KEY (`id`),
  UNIQUE KEY `idcard` (`idcard`),
  KEY `FK_tbl_device_tbl_category` (`cid`),
  KEY `FK_tbl_device_tbl_product` (`pid`),
  CONSTRAINT `FK_tbl_device_tbl_category` FOREIGN KEY (`cid`) REFERENCES `tbl_category` (`id`) ON DELETE CASCADE,
  CONSTRAINT `FK_tbl_device_tbl_product` FOREIGN KEY (`pid`) REFERENCES `tbl_product` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=30 DEFAULT CHARSET=utf8mb4;

-- 正在导出表  iotserver.tbl_device 的数据：~8 rows (大约)
/*!40000 ALTER TABLE `tbl_device` DISABLE KEYS */;
REPLACE INTO `tbl_device` (`id`, `device`, `idcard`, `cid`, `pid`, `ctime`) VALUES
	(15, '风扇', '风扇_1756382253162', 2, 9, '2025-08-28 19:57:33'),
	(16, '水泵', '水泵_1756382266904', 4, 9, '2025-08-28 19:57:47'),
	(17, 'LED', 'LED_1756382281808', 3, 9, '2025-08-28 19:58:02'),
	(19, '舵机', '舵机_1756443251992', 1, 9, '2025-08-29 12:54:12'),
	(26, '风扇(虚拟)', '风扇(虚拟)_1758765753654', 2, 19, '2025-09-25 10:02:34'),
	(27, '水泵(虚拟)', '水泵(虚拟)_1758765765978', 4, 19, '2025-09-25 10:02:46'),
	(28, 'LED(虚拟)', 'LED(虚拟)_1758765790855', 3, 19, '2025-09-25 10:03:11'),
	(29, '舵机(虚拟)', '舵机(虚拟)_1758765800524', 1, 19, '2025-09-25 10:03:21');
/*!40000 ALTER TABLE `tbl_device` ENABLE KEYS */;

-- 导出  表 iotserver.tbl_industry 结构
DROP TABLE IF EXISTS `tbl_industry`;
CREATE TABLE IF NOT EXISTS `tbl_industry` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `industry` varchar(50) NOT NULL COMMENT '所属行业',
  `title` varchar(50) NOT NULL COMMENT '标题',
  `content` text NOT NULL COMMENT '介绍内容',
  `logo` varchar(255) DEFAULT NULL COMMENT '宣传图',
  `ctime` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '发布时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4;

-- 正在导出表  iotserver.tbl_industry 的数据：~3 rows (大约)
/*!40000 ALTER TABLE `tbl_industry` DISABLE KEYS */;
REPLACE INTO `tbl_industry` (`id`, `industry`, `title`, `content`, `logo`, `ctime`) VALUES
	(2, '智慧大棚行业', '标题', '介绍内容', '/file/apple.webp', '2025-08-28 11:34:19'),
	(4, '智慧大棚行业', '标准', '标准内容', '/file/bg.jpg', '2025-08-28 11:37:58'),
	(6, '智慧大棚行业', '你好', 'Welcome', '/file/bg.png', '2025-09-03 21:42:24');
/*!40000 ALTER TABLE `tbl_industry` ENABLE KEYS */;

-- 导出  表 iotserver.tbl_product 结构
DROP TABLE IF EXISTS `tbl_product`;
CREATE TABLE IF NOT EXISTS `tbl_product` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `product` varchar(50) NOT NULL COMMENT '产品名称',
  `cid` int(11) DEFAULT NULL COMMENT '所属行政区',
  `uid` int(11) NOT NULL COMMENT '所属租户',
  `devip` varchar(50) DEFAULT NULL COMMENT '硬件ip地址',
  `clientid` varchar(50) DEFAULT NULL COMMENT 'mqtt设备id',
  `ctime` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `product` (`product`),
  KEY `FK_tbl_product_tbl_city` (`cid`),
  KEY `FK_tbl_product_tbl_user` (`uid`),
  CONSTRAINT `FK_tbl_product_tbl_city` FOREIGN KEY (`cid`) REFERENCES `tbl_city` (`id`) ON DELETE CASCADE,
  CONSTRAINT `FK_tbl_product_tbl_user` FOREIGN KEY (`uid`) REFERENCES `tbl_user` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=20 DEFAULT CHARSET=utf8mb4;

-- 正在导出表  iotserver.tbl_product 的数据：~3 rows (大约)
/*!40000 ALTER TABLE `tbl_product` DISABLE KEYS */;
REPLACE INTO `tbl_product` (`id`, `product`, `cid`, `uid`, `devip`, `clientid`, `ctime`) VALUES
	(9, '青岛大棚(真实)', 3, 3, 'http://192.168.137.251:8081', 'ogp9owha', '2025-08-28 19:57:07'),
	(10, '北京大棚', 1, 4, '', NULL, '2025-08-28 19:57:17'),
	(19, '虚拟大棚(设备模拟)', 3, 3, 'http://127.0.0.1:8081', 'ogp9owha', '2025-09-04 10:12:16');
/*!40000 ALTER TABLE `tbl_product` ENABLE KEYS */;

-- 导出  表 iotserver.tbl_user 结构
DROP TABLE IF EXISTS `tbl_user`;
CREATE TABLE IF NOT EXISTS `tbl_user` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user` varchar(50) NOT NULL COMMENT '姓名|昵称',
  `username` varchar(50) NOT NULL COMMENT '用户名|连小程序',
  `password` varchar(50) NOT NULL COMMENT '密码',
  `status` varchar(50) NOT NULL DEFAULT '租户' COMMENT '身份[租户,管理员]',
  `state` varchar(50) NOT NULL DEFAULT '未审核' COMMENT '租户审核[未审核,审核通过]',
  `mobile` varchar(50) DEFAULT NULL COMMENT '手机',
  `photo` varchar(255) DEFAULT NULL COMMENT '资质',
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`),
  UNIQUE KEY `mobile` (`mobile`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4;

-- 正在导出表  iotserver.tbl_user 的数据：~4 rows (大约)
/*!40000 ALTER TABLE `tbl_user` DISABLE KEYS */;
REPLACE INTO `tbl_user` (`id`, `user`, `username`, `password`, `status`, `state`, `mobile`, `photo`) VALUES
	(1, '管理员', 'admin', '123', '管理员', '审核通过', '181', NULL),
	(3, '张三', '张三', '123', '租户', '审核通过', '182', '/file/apple.jpeg'),
	(4, '李四', '李四', '123', '租户', '审核通过', '183', NULL),
	(6, '王五', '王五', '123', '租户', '未审核', '163', NULL);
/*!40000 ALTER TABLE `tbl_user` ENABLE KEYS */;

-- 导出  视图 iotserver.tpv_device 结构
DROP VIEW IF EXISTS `tpv_device`;
-- 创建临时表以解决视图依赖性错误
CREATE TABLE `tpv_device` (
	`id` INT(11) NOT NULL COMMENT '主键',
	`device` VARCHAR(50) NOT NULL COMMENT '设备名称' COLLATE 'utf8mb4_general_ci',
	`idcard` VARCHAR(50) NOT NULL COMMENT '设备唯一标识' COLLATE 'utf8mb4_general_ci',
	`cid` INT(11) NOT NULL COMMENT '设备类型',
	`pid` INT(11) NOT NULL COMMENT '所属产品',
	`ctime` DATETIME NOT NULL COMMENT '创建日期',
	`category` VARCHAR(50) NULL COMMENT '设备类型' COLLATE 'utf8mb4_general_ci',
	`pin` INT(11) NULL COMMENT '设备引脚'
) ENGINE=MyISAM;

-- 导出  视图 iotserver.tpv_product 结构
DROP VIEW IF EXISTS `tpv_product`;
-- 创建临时表以解决视图依赖性错误
CREATE TABLE `tpv_product` (
	`id` INT(11) NOT NULL COMMENT '主键',
	`product` VARCHAR(50) NOT NULL COMMENT '产品名称' COLLATE 'utf8mb4_general_ci',
	`cid` INT(11) NULL COMMENT '所属行政区',
	`uid` INT(11) NOT NULL COMMENT '所属租户',
	`devip` VARCHAR(50) NULL COMMENT '硬件ip地址' COLLATE 'utf8mb4_general_ci',
	`clientid` VARCHAR(50) NULL COMMENT 'mqtt设备id' COLLATE 'utf8mb4_general_ci',
	`ctime` DATETIME NOT NULL COMMENT '创建时间',
	`city` VARCHAR(50) NULL COMMENT '行政区' COLLATE 'utf8mb4_general_ci'
) ENGINE=MyISAM;

-- 导出  视图 iotserver.v_device 结构
DROP VIEW IF EXISTS `v_device`;
-- 创建临时表以解决视图依赖性错误
CREATE TABLE `v_device` (
	`id` INT(11) NOT NULL COMMENT '主键',
	`device` VARCHAR(50) NOT NULL COMMENT '设备名称' COLLATE 'utf8mb4_general_ci',
	`idcard` VARCHAR(50) NOT NULL COMMENT '设备唯一标识' COLLATE 'utf8mb4_general_ci',
	`cid` INT(11) NOT NULL COMMENT '设备类型',
	`pid` INT(11) NOT NULL COMMENT '所属产品',
	`ctime` DATETIME NOT NULL COMMENT '创建日期',
	`category` VARCHAR(50) NULL COMMENT '设备类型' COLLATE 'utf8mb4_general_ci',
	`pin` INT(11) NULL COMMENT '设备引脚',
	`product` VARCHAR(50) NULL COMMENT '产品名称' COLLATE 'utf8mb4_general_ci',
	`uid` INT(11) NULL COMMENT '所属租户'
) ENGINE=MyISAM;

-- 导出  视图 iotserver.v_product 结构
DROP VIEW IF EXISTS `v_product`;
-- 创建临时表以解决视图依赖性错误
CREATE TABLE `v_product` (
	`id` INT(11) NOT NULL COMMENT '主键',
	`product` VARCHAR(50) NOT NULL COMMENT '产品名称' COLLATE 'utf8mb4_general_ci',
	`cid` INT(11) NULL COMMENT '所属行政区',
	`uid` INT(11) NOT NULL COMMENT '所属租户',
	`devip` VARCHAR(50) NULL COMMENT '硬件ip地址' COLLATE 'utf8mb4_general_ci',
	`clientid` VARCHAR(50) NULL COMMENT 'mqtt设备id' COLLATE 'utf8mb4_general_ci',
	`ctime` DATETIME NOT NULL COMMENT '创建时间',
	`city` VARCHAR(50) NULL COMMENT '行政区' COLLATE 'utf8mb4_general_ci',
	`user` VARCHAR(50) NULL COMMENT '姓名|昵称' COLLATE 'utf8mb4_general_ci'
) ENGINE=MyISAM;

-- 导出  视图 iotserver.tpv_device 结构
DROP VIEW IF EXISTS `tpv_device`;
-- 移除临时表并创建最终视图结构
DROP TABLE IF EXISTS `tpv_device`;
CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `tpv_device` AS select `tbl_device`.`id` AS `id`,`tbl_device`.`device` AS `device`,`tbl_device`.`idcard` AS `idcard`,`tbl_device`.`cid` AS `cid`,`tbl_device`.`pid` AS `pid`,`tbl_device`.`ctime` AS `ctime`,`tbl_category`.`category` AS `category`,`tbl_category`.`pin` AS `pin` from (`tbl_device` left join `tbl_category` on((`tbl_device`.`cid` = `tbl_category`.`id`)));

-- 导出  视图 iotserver.tpv_product 结构
DROP VIEW IF EXISTS `tpv_product`;
-- 移除临时表并创建最终视图结构
DROP TABLE IF EXISTS `tpv_product`;
CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `tpv_product` AS select `tbl_product`.`id` AS `id`,`tbl_product`.`product` AS `product`,`tbl_product`.`cid` AS `cid`,`tbl_product`.`uid` AS `uid`,`tbl_product`.`devip` AS `devip`,`tbl_product`.`clientid` AS `clientid`,`tbl_product`.`ctime` AS `ctime`,`tbl_city`.`city` AS `city` from (`tbl_product` left join `tbl_city` on((`tbl_product`.`cid` = `tbl_city`.`id`)));

-- 导出  视图 iotserver.v_device 结构
DROP VIEW IF EXISTS `v_device`;
-- 移除临时表并创建最终视图结构
DROP TABLE IF EXISTS `v_device`;
CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`%` SQL SECURITY DEFINER VIEW `v_device` AS select `tpv_device`.`id` AS `id`,`tpv_device`.`device` AS `device`,`tpv_device`.`idcard` AS `idcard`,`tpv_device`.`cid` AS `cid`,`tpv_device`.`pid` AS `pid`,`tpv_device`.`ctime` AS `ctime`,`tpv_device`.`category` AS `category`,`tpv_device`.`pin` AS `pin`,`tbl_product`.`product` AS `product`,`tbl_product`.`uid` AS `uid` from (`tpv_device` left join `tbl_product` on((`tpv_device`.`pid` = `tbl_product`.`id`)));

-- 导出  视图 iotserver.v_product 结构
DROP VIEW IF EXISTS `v_product`;
-- 移除临时表并创建最终视图结构
DROP TABLE IF EXISTS `v_product`;
CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `v_product` AS select `tpv_product`.`id` AS `id`,`tpv_product`.`product` AS `product`,`tpv_product`.`cid` AS `cid`,`tpv_product`.`uid` AS `uid`,`tpv_product`.`devip` AS `devip`,`tpv_product`.`clientid` AS `clientid`,`tpv_product`.`ctime` AS `ctime`,`tpv_product`.`city` AS `city`,`tbl_user`.`user` AS `user` from (`tpv_product` left join `tbl_user` on((`tpv_product`.`uid` = `tbl_user`.`id`)));

/*!40101 SET SQL_MODE=IFNULL(@OLD_SQL_MODE, '') */;
/*!40014 SET FOREIGN_KEY_CHECKS=IF(@OLD_FOREIGN_KEY_CHECKS IS NULL, 1, @OLD_FOREIGN_KEY_CHECKS) */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
