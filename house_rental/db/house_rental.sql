/*
 Navicat Premium Dump SQL

 Source Server         : 127.0.0.1
 Source Server Type    : MySQL
 Source Server Version : 80100 (8.1.0)
 Source Host           : 127.0.0.1:3306
 Source Schema         : house_rental

 Target Server Type    : MySQL
 Target Server Version : 80100 (8.1.0)
 File Encoding         : 65001

 Date: 17/10/2025 16:31:45
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for camera
-- ----------------------------
DROP TABLE IF EXISTS `camera`;
CREATE TABLE `camera` (
  `id` int NOT NULL AUTO_INCREMENT,
  `plot_id` int NOT NULL COMMENT '所属小区ID',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '名称',
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `number` varchar(255) DEFAULT NULL COMMENT '摄像头编号',
  `status` varchar(255) DEFAULT NULL COMMENT '状态、正常，损坏',
  `photo` varchar(255) DEFAULT NULL COMMENT '照片',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='摄像头数据';

-- ----------------------------
-- Records of camera
-- ----------------------------
BEGIN;
INSERT INTO `camera` (`id`, `plot_id`, `title`, `description`, `create_time`, `number`, `status`, `photo`) VALUES (1, 2, '北广场朝南1号设备', '', '2025-04-04 01:20:28', 'CAM-7007945096514', '正常', 'upload/1743700821955.png');
COMMIT;

-- ----------------------------
-- Table structure for charge
-- ----------------------------
DROP TABLE IF EXISTS `charge`;
CREATE TABLE `charge` (
  `id` int NOT NULL AUTO_INCREMENT,
  `type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '房租、收入押金、水费、电费、退还押金、其他',
  `create_time` datetime DEFAULT NULL COMMENT '收取时间',
  `description` varchar(255) DEFAULT NULL COMMENT '备注',
  `hetong_id` int NOT NULL COMMENT '合同ID',
  `price` decimal(10,2) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='收费数据';

-- ----------------------------
-- Records of charge
-- ----------------------------
BEGIN;
INSERT INTO `charge` (`id`, `type`, `create_time`, `description`, `hetong_id`, `price`) VALUES (1, '收入押金', '2025-01-01 09:00:00', '押二付一标准', 1, 13000.00);
INSERT INTO `charge` (`id`, `type`, `create_time`, `description`, `hetong_id`, `price`) VALUES (2, '房租', '2025-01-01 10:00:00', '2025年1月租金', 1, 6500.00);
INSERT INTO `charge` (`id`, `type`, `create_time`, `description`, `hetong_id`, `price`) VALUES (3, '水费', '2025-01-28 14:30:00', '1月用水12吨', 1, 84.00);
INSERT INTO `charge` (`id`, `type`, `create_time`, `description`, `hetong_id`, `price`) VALUES (4, '电费', '2025-01-28 14:35:00', '1月用电320度', 1, 217.60);
INSERT INTO `charge` (`id`, `type`, `create_time`, `description`, `hetong_id`, `price`) VALUES (5, '房租', '2025-02-01 10:00:00', '2025年2月租金', 1, 6500.00);
INSERT INTO `charge` (`id`, `type`, `create_time`, `description`, `hetong_id`, `price`) VALUES (6, '水费', '2025-02-25 15:00:00', '2月用水9吨', 1, 63.00);
INSERT INTO `charge` (`id`, `type`, `create_time`, `description`, `hetong_id`, `price`) VALUES (7, '电费', '2025-02-25 15:05:00', '2月用电280度', 1, 190.40);
INSERT INTO `charge` (`id`, `type`, `create_time`, `description`, `hetong_id`, `price`) VALUES (8, '房租', '2025-03-01 10:00:00', '2025年3月租金', 1, 6500.00);
INSERT INTO `charge` (`id`, `type`, `create_time`, `description`, `hetong_id`, `price`) VALUES (9, '水费', '2025-03-30 16:00:00', '3月用水15吨', 1, 105.00);
INSERT INTO `charge` (`id`, `type`, `create_time`, `description`, `hetong_id`, `price`) VALUES (10, '电费', '2025-03-30 16:05:00', '3月用电350度', 1, 238.00);
INSERT INTO `charge` (`id`, `type`, `create_time`, `description`, `hetong_id`, `price`) VALUES (11, '退还押金', '2025-04-05 14:00:00', '扣除维修费后返还', 1, 12500.00);
INSERT INTO `charge` (`id`, `type`, `create_time`, `description`, `hetong_id`, `price`) VALUES (12, '收入押金', '2025-02-01 09:30:00', '商业押金三个月', 2, 36000.00);
INSERT INTO `charge` (`id`, `type`, `create_time`, `description`, `hetong_id`, `price`) VALUES (13, '房租', '2025-02-01 10:00:00', '2025年2月租金', 2, 12000.00);
INSERT INTO `charge` (`id`, `type`, `create_time`, `description`, `hetong_id`, `price`) VALUES (14, '其他', '2025-02-05 11:00:00', '物业费', 2, 1500.00);
INSERT INTO `charge` (`id`, `type`, `create_time`, `description`, `hetong_id`, `price`) VALUES (15, '水费', '2025-02-28 17:00:00', '商业用水20吨', 2, 300.00);
INSERT INTO `charge` (`id`, `type`, `create_time`, `description`, `hetong_id`, `price`) VALUES (16, '电费', '2025-02-28 17:05:00', '商业用电1500度', 2, 1650.00);
INSERT INTO `charge` (`id`, `type`, `create_time`, `description`, `hetong_id`, `price`) VALUES (17, '房租', '2025-03-01 10:00:00', '2025年3月租金', 2, 12000.00);
INSERT INTO `charge` (`id`, `type`, `create_time`, `description`, `hetong_id`, `price`) VALUES (18, '其他', '2025-03-05 11:00:00', '广告位费用', 2, 800.00);
INSERT INTO `charge` (`id`, `type`, `create_time`, `description`, `hetong_id`, `price`) VALUES (19, '水费', '2025-03-31 18:00:00', '商业用水25吨', 2, 375.00);
INSERT INTO `charge` (`id`, `type`, `create_time`, `description`, `hetong_id`, `price`) VALUES (20, '电费', '2025-03-31 18:05:00', '商业用电1800度', 2, 1980.00);
INSERT INTO `charge` (`id`, `type`, `create_time`, `description`, `hetong_id`, `price`) VALUES (21, '退还押金', '2025-04-10 15:30:00', '全额退还商铺押金', 2, 36000.00);
COMMIT;

-- ----------------------------
-- Table structure for config
-- ----------------------------
DROP TABLE IF EXISTS `config`;
CREATE TABLE `config` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '配置参数名称',
  `value` varchar(100) DEFAULT NULL COMMENT '配置参数值',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb3 COMMENT='配置文件';

-- ----------------------------
-- Records of config
-- ----------------------------
BEGIN;
INSERT INTO `config` (`id`, `name`, `value`) VALUES (1, 'picture1', 'upload/picture1.jpg');
INSERT INTO `config` (`id`, `name`, `value`) VALUES (2, 'picture2', 'upload/picture2.jpg');
INSERT INTO `config` (`id`, `name`, `value`) VALUES (3, 'picture3', 'upload/picture3.jpg');
COMMIT;

-- ----------------------------
-- Table structure for entrance
-- ----------------------------
DROP TABLE IF EXISTS `entrance`;
CREATE TABLE `entrance` (
  `id` int NOT NULL AUTO_INCREMENT,
  `type` varchar(255) DEFAULT NULL COMMENT '人脸识别、访客登记',
  `name` varchar(255) DEFAULT NULL COMMENT '进出人姓名',
  `phone` varchar(255) DEFAULT NULL COMMENT '进出人联系方式',
  `in_time` datetime DEFAULT NULL COMMENT '进出时间',
  `inout` varchar(255) DEFAULT NULL COMMENT '进入、出门',
  `photo` varchar(255) DEFAULT NULL COMMENT '人脸识别照片，仅type=人脸识别时存在',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='门禁管理';

-- ----------------------------
-- Records of entrance
-- ----------------------------
BEGIN;
INSERT INTO `entrance` (`id`, `type`, `name`, `phone`, `in_time`, `inout`, `photo`) VALUES (2, '访客登记', '王二狗', '15993999878', '2025-04-03 23:51:48', '进入', '');
COMMIT;

-- ----------------------------
-- Table structure for fangwuleixing
-- ----------------------------
DROP TABLE IF EXISTS `fangwuleixing`;
CREATE TABLE `fangwuleixing` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `fangwuleixing` varchar(200) NOT NULL COMMENT '房屋类型',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=23 DEFAULT CHARSET=utf8mb3 COMMENT='房屋类型';

-- ----------------------------
-- Records of fangwuleixing
-- ----------------------------
BEGIN;
INSERT INTO `fangwuleixing` (`id`, `addtime`, `fangwuleixing`) VALUES (1, '2025-04-04 12:28:07', '普通住宅');
INSERT INTO `fangwuleixing` (`id`, `addtime`, `fangwuleixing`) VALUES (2, '2025-04-04 12:28:07', '公寓');
INSERT INTO `fangwuleixing` (`id`, `addtime`, `fangwuleixing`) VALUES (3, '2025-04-04 12:28:07', '别墅');
INSERT INTO `fangwuleixing` (`id`, `addtime`, `fangwuleixing`) VALUES (4, '2025-04-04 12:28:07', '商住两用');
INSERT INTO `fangwuleixing` (`id`, `addtime`, `fangwuleixing`) VALUES (5, '2025-04-04 12:28:07', '酒店式公寓');
INSERT INTO `fangwuleixing` (`id`, `addtime`, `fangwuleixing`) VALUES (6, '2025-04-04 12:28:07', '经济适用房');
INSERT INTO `fangwuleixing` (`id`, `addtime`, `fangwuleixing`) VALUES (7, '2025-04-04 12:28:07', '限价商品房');
INSERT INTO `fangwuleixing` (`id`, `addtime`, `fangwuleixing`) VALUES (8, '2025-04-04 12:28:07', '共有产权房');
INSERT INTO `fangwuleixing` (`id`, `addtime`, `fangwuleixing`) VALUES (9, '2025-04-04 12:28:07', '农村自建房');
INSERT INTO `fangwuleixing` (`id`, `addtime`, `fangwuleixing`) VALUES (10, '2025-04-04 12:28:07', '四合院');
INSERT INTO `fangwuleixing` (`id`, `addtime`, `fangwuleixing`) VALUES (11, '2025-04-04 12:28:07', '写字楼');
INSERT INTO `fangwuleixing` (`id`, `addtime`, `fangwuleixing`) VALUES (12, '2025-04-04 12:28:07', '商铺');
INSERT INTO `fangwuleixing` (`id`, `addtime`, `fangwuleixing`) VALUES (13, '2025-04-04 12:28:07', '厂房仓库');
INSERT INTO `fangwuleixing` (`id`, `addtime`, `fangwuleixing`) VALUES (14, '2025-04-04 12:28:07', '保障性住房');
INSERT INTO `fangwuleixing` (`id`, `addtime`, `fangwuleixing`) VALUES (15, '2025-04-04 12:28:07', '人才公寓');
INSERT INTO `fangwuleixing` (`id`, `addtime`, `fangwuleixing`) VALUES (16, '2025-04-04 12:28:07', '老旧小区住宅');
INSERT INTO `fangwuleixing` (`id`, `addtime`, `fangwuleixing`) VALUES (17, '2025-04-04 12:28:07', '公租房');
INSERT INTO `fangwuleixing` (`id`, `addtime`, `fangwuleixing`) VALUES (18, '2025-04-04 12:28:07', '联排别墅');
INSERT INTO `fangwuleixing` (`id`, `addtime`, `fangwuleixing`) VALUES (19, '2025-04-04 12:28:07', '叠拼别墅');
INSERT INTO `fangwuleixing` (`id`, `addtime`, `fangwuleixing`) VALUES (20, '2025-04-04 12:28:07', '花园洋房');
INSERT INTO `fangwuleixing` (`id`, `addtime`, `fangwuleixing`) VALUES (21, '2025-04-04 12:28:07', '历史保护建筑');
INSERT INTO `fangwuleixing` (`id`, `addtime`, `fangwuleixing`) VALUES (22, '2025-04-04 12:28:07', '自住型商品房');
COMMIT;

-- ----------------------------
-- Table structure for fangyuanxinxi
-- ----------------------------
DROP TABLE IF EXISTS `fangyuanxinxi`;
CREATE TABLE `fangyuanxinxi` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `fangwumingcheng` varchar(200) NOT NULL COMMENT '房屋名称',
  `fangwuleixing` varchar(200) NOT NULL COMMENT '房屋类型',
  `fangwutupian` longtext COMMENT '房屋图片',
  `fangwudizhi` varchar(200) NOT NULL COMMENT '房屋地址',
  `zhuangtai` varchar(200) NOT NULL COMMENT '状态',
  `chaoxiang` varchar(200) DEFAULT NULL COMMENT '朝向',
  `mianji` varchar(200) DEFAULT NULL COMMENT '面积',
  `peizhi` longtext COMMENT '配置',
  `zujin` int NOT NULL COMMENT '租金',
  `fangwuxiangqing` longtext COMMENT '房屋详情',
  `fangdongzhanghao` varchar(200) DEFAULT NULL COMMENT '房东账号',
  `fangdongxingming` varchar(200) DEFAULT NULL COMMENT '房东姓名',
  `lianxishouji` varchar(200) DEFAULT NULL COMMENT '联系手机',
  `faburiqi` date DEFAULT NULL COMMENT '发布日期',
  `plot` varchar(255) DEFAULT NULL COMMENT '小区',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb3 COMMENT='房源信息';

-- ----------------------------
-- Records of fangyuanxinxi
-- ----------------------------
BEGIN;
INSERT INTO `fangyuanxinxi` (`id`, `addtime`, `fangwumingcheng`, `fangwuleixing`, `fangwutupian`, `fangwudizhi`, `zhuangtai`, `chaoxiang`, `mianji`, `peizhi`, `zujin`, `fangwuxiangqing`, `fangdongzhanghao`, `fangdongxingming`, `lianxishouji`, `faburiqi`, `plot`) VALUES (1, '2025-04-04 12:31:08', '丽江家园精装两居', '普通住宅', 'upload/1743497645689.jpeg', '上海市980号3栋202室', '出租中', '南北', '89㎡', '地暖/指纹锁/品牌家电', 7200, '中间楼层无遮挡，满五唯一住房', 'ljjy_owner01', '陈志强', '13912345678', '2023-08-10', '1');
INSERT INTO `fangyuanxinxi` (`id`, `addtime`, `fangwumingcheng`, `fangwuleixing`, `fangwutupian`, `fangwudizhi`, `zhuangtai`, `chaoxiang`, `mianji`, `peizhi`, `zujin`, `fangwuxiangqing`, `fangdongzhanghao`, `fangdongxingming`, `lianxishouji`, `faburiqi`, `plot`) VALUES (2, '2025-04-04 12:31:08', '丽江家园顶楼复式', '公寓', 'upload/1743497645689.jpeg', '上海市980号8栋1201室', '预租', '东南', '136㎡', 'LOFT结构/星空露台', 15000, '双层挑高设计，赠送阁楼储物间', 'ljjy_owner02', '吴雪梅', '18622223333', '2023-09-01', '1');
INSERT INTO `fangyuanxinxi` (`id`, `addtime`, `fangwumingcheng`, `fangwuleixing`, `fangwutupian`, `fangwudizhi`, `zhuangtai`, `chaoxiang`, `mianji`, `peizhi`, `zujin`, `fangwuxiangqing`, `fangdongzhanghao`, `fangdongxingming`, `lianxishouji`, `faburiqi`, `plot`) VALUES (3, '2025-04-04 12:31:08', '丽水苑江景三居', '普通住宅', 'upload/1743500426981.jpg', '九龙路890号B座12层', '已出租', '西南', '112㎡', '全景落地窗/智能马桶', 9800, '直面黄浦江，含两个产权车位', 'lsy_owner01', '张立伟', '15844445555', '2023-07-15', '2');
INSERT INTO `fangyuanxinxi` (`id`, `addtime`, `fangwumingcheng`, `fangwuleixing`, `fangwutupian`, `fangwudizhi`, `zhuangtai`, `chaoxiang`, `mianji`, `peizhi`, `zujin`, `fangwuxiangqing`, `fangdongzhanghao`, `fangdongxingming`, `lianxishouji`, `faburiqi`, `plot`) VALUES (4, '2025-04-04 12:31:08', '丽水苑精品一居', '公寓', 'upload/1743500426981.jpg', '九龙路890号A座5层506室', '出租中', '北', '58㎡', '开放式厨房/新风系统', 6800, '适合单身白领，押一付三', 'lsy_owner02', '王丽娜', '18166667777', '2023-08-25', '2');
INSERT INTO `fangyuanxinxi` (`id`, `addtime`, `fangwumingcheng`, `fangwuleixing`, `fangwutupian`, `fangwudizhi`, `zhuangtai`, `chaoxiang`, `mianji`, `peizhi`, `zujin`, `fangwuxiangqing`, `fangdongzhanghao`, `fangdongxingming`, `lianxishouji`, `faburiqi`, `plot`) VALUES (5, '2025-04-04 12:31:08', '丽江家园花园洋房', '花园洋房', 'upload/1743497645689.jpeg', '上海市980号1栋101室', '出租中', '南北', '158㎡', '私家花园/双主卧套房', 22000, '法式装修风格，带独立入户电梯', 'ljjy_owner03', '李国华', '13811223344', '2023-09-05', '1');
INSERT INTO `fangyuanxinxi` (`id`, `addtime`, `fangwumingcheng`, `fangwuleixing`, `fangwutupian`, `fangwudizhi`, `zhuangtai`, `chaoxiang`, `mianji`, `peizhi`, `zujin`, `fangwuxiangqing`, `fangdongzhanghao`, `fangdongxingming`, `lianxishouji`, `faburiqi`, `plot`) VALUES (6, '2025-04-04 12:31:08', '丽水苑临街商铺', '商铺', 'upload/1743500426981.jpg', '九龙路890号临街1-3号', '出租中', '临街', '80㎡', '可做餐饮/独立水电', 25000, '人流量密集，适合连锁品牌', 'lsy_owner03', '周明宇', '18988889999', '2023-06-20', '2');
INSERT INTO `fangyuanxinxi` (`id`, `addtime`, `fangwumingcheng`, `fangwuleixing`, `fangwutupian`, `fangwudizhi`, `zhuangtai`, `chaoxiang`, `mianji`, `peizhi`, `zujin`, `fangwuxiangqing`, `fangdongzhanghao`, `fangdongxingming`, `lianxishouji`, `faburiqi`, `plot`) VALUES (7, '2025-04-04 12:31:08', '临街商铺', '商铺', 'upload/1743500426981.jpg', '九龙路890号临街1-3号', '出租中', '临街', '80㎡', '可做餐饮/独立水电', 25000, '人流量密集，适合连锁品牌', 'lsy_owner03', '周明宇', '18988889999', '2023-06-20', '3');
INSERT INTO `fangyuanxinxi` (`id`, `addtime`, `fangwumingcheng`, `fangwuleixing`, `fangwutupian`, `fangwudizhi`, `zhuangtai`, `chaoxiang`, `mianji`, `peizhi`, `zujin`, `fangwuxiangqing`, `fangdongzhanghao`, `fangdongxingming`, `lianxishouji`, `faburiqi`, `plot`) VALUES (8, '2025-04-04 12:31:08', '临街商铺', '商铺', 'upload/1743500426981.jpg', '九龙路890号临街1-3号', '出租中', '临街', '80㎡', '可做餐饮/独立水电', 25000, '人流量密集，适合连锁品牌', 'lsy_owner03', '周明宇', '18988889999', '2023-06-20', '4');
INSERT INTO `fangyuanxinxi` (`id`, `addtime`, `fangwumingcheng`, `fangwuleixing`, `fangwutupian`, `fangwudizhi`, `zhuangtai`, `chaoxiang`, `mianji`, `peizhi`, `zujin`, `fangwuxiangqing`, `fangdongzhanghao`, `fangdongxingming`, `lianxishouji`, `faburiqi`, `plot`) VALUES (9, '2025-04-04 12:31:08', '临街商铺', '商铺', 'upload/1743500426981.jpg', '九龙路890号临街1-3号', '出租中', '临街', '80㎡', '可做餐饮/独立水电', 25000, '人流量密集，适合连锁品牌', 'lsy_owner03', '周明宇', '18988889999', '2023-06-20', '5');
INSERT INTO `fangyuanxinxi` (`id`, `addtime`, `fangwumingcheng`, `fangwuleixing`, `fangwutupian`, `fangwudizhi`, `zhuangtai`, `chaoxiang`, `mianji`, `peizhi`, `zujin`, `fangwuxiangqing`, `fangdongzhanghao`, `fangdongxingming`, `lianxishouji`, `faburiqi`, `plot`) VALUES (10, '2025-04-04 12:31:08', '临街商铺', '商铺', 'upload/1743500426981.jpg', '九龙路890号临街1-3号', '出租中', '临街', '80㎡', '可做餐饮/独立水电', 25000, '人流量密集，适合连锁品牌', 'lsy_owner03', '周明宇', '18988889999', '2023-06-20', '6');
INSERT INTO `fangyuanxinxi` (`id`, `addtime`, `fangwumingcheng`, `fangwuleixing`, `fangwutupian`, `fangwudizhi`, `zhuangtai`, `chaoxiang`, `mianji`, `peizhi`, `zujin`, `fangwuxiangqing`, `fangdongzhanghao`, `fangdongxingming`, `lianxishouji`, `faburiqi`, `plot`) VALUES (11, '2025-04-04 12:31:08', '临街商铺', '商铺', 'upload/1743500426981.jpg', '九龙路890号临街1-3号', '出租中', '临街', '80㎡', '可做餐饮/独立水电', 25000, '人流量密集，适合连锁品牌', 'lsy_owner03', '周明宇', '18988889999', '2023-06-20', '7');
INSERT INTO `fangyuanxinxi` (`id`, `addtime`, `fangwumingcheng`, `fangwuleixing`, `fangwutupian`, `fangwudizhi`, `zhuangtai`, `chaoxiang`, `mianji`, `peizhi`, `zujin`, `fangwuxiangqing`, `fangdongzhanghao`, `fangdongxingming`, `lianxishouji`, `faburiqi`, `plot`) VALUES (12, '2025-04-04 12:31:08', '临街商铺', '商铺', 'upload/1743500426981.jpg', '九龙路890号临街1-3号', '出租中', '临街', '80㎡', '可做餐饮/独立水电', 25000, '人流量密集，适合连锁品牌', 'lsy_owner03', '周明宇', '18988889999', '2023-06-20', '8');
INSERT INTO `fangyuanxinxi` (`id`, `addtime`, `fangwumingcheng`, `fangwuleixing`, `fangwutupian`, `fangwudizhi`, `zhuangtai`, `chaoxiang`, `mianji`, `peizhi`, `zujin`, `fangwuxiangqing`, `fangdongzhanghao`, `fangdongxingming`, `lianxishouji`, `faburiqi`, `plot`) VALUES (13, '2025-04-04 12:31:08', '临街商铺', '商铺', 'upload/1743500426981.jpg', '九龙路890号临街1-3号', '出租中', '临街', '80㎡', '可做餐饮/独立水电', 25000, '人流量密集，适合连锁品牌', 'lsy_owner03', '周明宇', '18988889999', '2023-06-20', '9');
COMMIT;

-- ----------------------------
-- Table structure for hetongxinxi
-- ----------------------------
DROP TABLE IF EXISTS `hetongxinxi`;
CREATE TABLE `hetongxinxi` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `fangwumingcheng` varchar(200) DEFAULT NULL COMMENT '房屋名称',
  `fangwuleixing` varchar(200) DEFAULT NULL COMMENT '房屋类型',
  `fangwudizhi` varchar(200) DEFAULT NULL COMMENT '房屋地址',
  `zujin` varchar(200) DEFAULT NULL COMMENT '租金',
  `fangdongxingming` varchar(200) DEFAULT NULL COMMENT '房东姓名',
  `lianxishouji` varchar(200) DEFAULT NULL COMMENT '联系手机',
  `hetongfujian` longtext COMMENT '合同附件',
  `yonghu_id` int DEFAULT NULL COMMENT '租户ID',
  `xingming` varchar(200) DEFAULT NULL COMMENT '姓名',
  `shoujihaoma` varchar(200) DEFAULT NULL COMMENT '手机号码',
  `qiandingriqi` date DEFAULT NULL COMMENT '签订日期',
  `qiandingbeizhu` longtext COMMENT '签订备注',
  `is_refund` varchar(255) DEFAULT NULL COMMENT '是否退租',
  `fangwu_id` int NOT NULL COMMENT '房屋ID',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb3 COMMENT='合同信息';

-- ----------------------------
-- Records of hetongxinxi
-- ----------------------------
BEGIN;
INSERT INTO `hetongxinxi` (`id`, `addtime`, `fangwumingcheng`, `fangwuleixing`, `fangwudizhi`, `zujin`, `fangdongxingming`, `lianxishouji`, `hetongfujian`, `yonghu_id`, `xingming`, `shoujihaoma`, `qiandingriqi`, `qiandingbeizhu`, `is_refund`, `fangwu_id`) VALUES (1, '2025-04-04 13:09:54', '丽江家园精装两居', '普通住宅', '上海市980号3栋202室', '7200', '陈志强', '13912345678', '', 11, '张伟', '13812345678', '2025-04-29', '22222', '否', 1);
INSERT INTO `hetongxinxi` (`id`, `addtime`, `fangwumingcheng`, `fangwuleixing`, `fangwudizhi`, `zujin`, `fangdongxingming`, `lianxishouji`, `hetongfujian`, `yonghu_id`, `xingming`, `shoujihaoma`, `qiandingriqi`, `qiandingbeizhu`, `is_refund`, `fangwu_id`) VALUES (2, '2025-04-04 13:14:47', '丽江家园精装两居', '普通住宅', '上海市980号3栋202室', '7200', '陈志强', '13912345678', '', 11, '张伟', '13812345678', '2025-04-30', '1', '是', 1);
INSERT INTO `hetongxinxi` (`id`, `addtime`, `fangwumingcheng`, `fangwuleixing`, `fangwudizhi`, `zujin`, `fangdongxingming`, `lianxishouji`, `hetongfujian`, `yonghu_id`, `xingming`, `shoujihaoma`, `qiandingriqi`, `qiandingbeizhu`, `is_refund`, `fangwu_id`) VALUES (3, '2025-04-11 22:56:31', '丽江家园顶楼复式', '公寓', '上海市980号8栋1201室', '15000', '吴雪梅', '18622223333', '', NULL, '', '', NULL, '', NULL, 2);
COMMIT;

-- ----------------------------
-- Table structure for plot
-- ----------------------------
DROP TABLE IF EXISTS `plot`;
CREATE TABLE `plot` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '小区名字',
  `lnglat` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '经纬度，逗号分隔',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '地址',
  `photo` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '图片',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='小区';

-- ----------------------------
-- Records of plot
-- ----------------------------
BEGIN;
INSERT INTO `plot` (`id`, `name`, `lnglat`, `address`, `photo`) VALUES (1, '丽江家园', '121.50882272780257,31.085945077227958', '上海市980号', 'upload/1743497645689.jpeg');
INSERT INTO `plot` (`id`, `name`, `lnglat`, `address`, `photo`) VALUES (2, '丽水苑', '121.51186924110911,31.078253329475075', '九龙路890号', 'upload/1743500426981.jpg');
INSERT INTO `plot` (`id`, `name`, `lnglat`, `address`, `photo`) VALUES (3, '陈行一村', '121.287683,31.221545', '龙七路789号', 'upload/1743497645689.jpeg');
INSERT INTO `plot` (`id`, `name`, `lnglat`, `address`, `photo`) VALUES (4, '浦秀苑', '121.493777,31.083618', '浦锦路120号', 'upload/1743497645689.jpeg');
INSERT INTO `plot` (`id`, `name`, `lnglat`, `address`, `photo`) VALUES (5, '浦秀馨苑', '121.489821,31.086541', '浦锦路129号', 'upload/1743497645689.jpeg');
INSERT INTO `plot` (`id`, `name`, `lnglat`, `address`, `photo`) VALUES (6, '世博家园五街坊', '121.502417,31.080404', '浦锦路999号', 'upload/1743497645689.jpeg');
INSERT INTO `plot` (`id`, `name`, `lnglat`, `address`, `photo`) VALUES (7, '世博家园六街坊', '121.500243,31.079575', '浦锦路9999号', 'upload/1743497645689.jpeg');
INSERT INTO `plot` (`id`, `name`, `lnglat`, `address`, `photo`) VALUES (8, '世博家园八街坊', '121.503223,31.077706', '浦锦路128号', 'upload/1743497645689.jpeg');
INSERT INTO `plot` (`id`, `name`, `lnglat`, `address`, `photo`) VALUES (9, '世博家园十一街坊', '121.504448,31.074611', '浦锦路45号', 'upload/1743497645689.jpeg');
COMMIT;

-- ----------------------------
-- Table structure for qiuzuhuifu
-- ----------------------------
DROP TABLE IF EXISTS `qiuzuhuifu`;
CREATE TABLE `qiuzuhuifu` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `qiuzumingcheng` varchar(200) DEFAULT NULL COMMENT '求租名称',
  `qiuzuleixing` varchar(200) DEFAULT NULL COMMENT '求租类型',
  `chengshouzujin` varchar(200) DEFAULT NULL COMMENT '承受租金范围',
  `qiuzudizhi` varchar(200) DEFAULT NULL COMMENT '求租地址',
  `zhanghao` varchar(200) DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) DEFAULT NULL COMMENT '姓名',
  `huifuneirong` longtext COMMENT '回复内容',
  `fangdongzhanghao` varchar(200) DEFAULT NULL COMMENT '房东账号',
  `fangdongxingming` varchar(200) DEFAULT NULL COMMENT '房东姓名',
  `lianxishouji` varchar(200) DEFAULT NULL COMMENT '联系手机',
  `huifushijian` datetime DEFAULT NULL COMMENT '回复时间',
  `sfsh` varchar(200) DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COMMENT '审核回复',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=159 DEFAULT CHARSET=utf8mb3 COMMENT='求租回复';

-- ----------------------------
-- Records of qiuzuhuifu
-- ----------------------------
BEGIN;
COMMIT;

-- ----------------------------
-- Table structure for qiuzuxinxi
-- ----------------------------
DROP TABLE IF EXISTS `qiuzuxinxi`;
CREATE TABLE `qiuzuxinxi` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `qiuzumingcheng` varchar(200) NOT NULL COMMENT '求租名称',
  `qiuzuleixing` varchar(200) NOT NULL COMMENT '求租类型',
  `chengshouzujin` varchar(200) NOT NULL COMMENT '承受租金范围',
  `qiuzudizhi` varchar(200) NOT NULL COMMENT '求租地址',
  `qu` varchar(200) DEFAULT NULL COMMENT '区',
  `xian` varchar(200) DEFAULT NULL COMMENT '县',
  `xuqiuneirong` longtext COMMENT '需求内容',
  `zhanghao` varchar(200) DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) DEFAULT NULL COMMENT '姓名',
  `shoujihaoma` varchar(200) DEFAULT NULL COMMENT '手机号码',
  `sfsh` varchar(200) DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COMMENT '审核回复',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1745035604305 DEFAULT CHARSET=utf8mb3 COMMENT='求租信息';

-- ----------------------------
-- Records of qiuzuxinxi
-- ----------------------------
BEGIN;
INSERT INTO `qiuzuxinxi` (`id`, `addtime`, `qiuzumingcheng`, `qiuzuleixing`, `chengshouzujin`, `qiuzudizhi`, `qu`, `xian`, `xuqiuneirong`, `zhanghao`, `xingming`, `shoujihaoma`, `sfsh`, `shhf`) VALUES (1745035604304, '2025-04-19 12:06:43', '123123123123', '', '', '123123123', '', '', '<p>阿萨阿水淀粉</p>', '999', 'afasdf', '18089075678', '待审核', '');
COMMIT;

-- ----------------------------
-- Table structure for token
-- ----------------------------
DROP TABLE IF EXISTS `token`;
CREATE TABLE `token` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `userid` bigint NOT NULL COMMENT '用户id',
  `username` varchar(100) NOT NULL COMMENT '用户名',
  `tablename` varchar(100) DEFAULT NULL COMMENT '表名',
  `role` varchar(100) DEFAULT NULL COMMENT '角色',
  `token` varchar(200) NOT NULL COMMENT '密码',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  `expiratedtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '过期时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb3 COMMENT='token表';

-- ----------------------------
-- Records of token
-- ----------------------------
BEGIN;
INSERT INTO `token` (`id`, `userid`, `username`, `tablename`, `role`, `token`, `addtime`, `expiratedtime`) VALUES (1, 1, 'admin', 'users', '管理员', 'vc90zjjax6wft2q4odszch6cm1daj7dx', '2025-04-01 11:36:44', '2025-10-16 20:10:40');
INSERT INTO `token` (`id`, `userid`, `username`, `tablename`, `role`, `token`, `addtime`, `expiratedtime`) VALUES (2, 3, '1', 'users', '工作人员', 'ngjzxjqb3unq36mojy3lasussg14r1t3', '2025-04-19 09:47:55', '2025-10-16 20:31:05');
INSERT INTO `token` (`id`, `userid`, `username`, `tablename`, `role`, `token`, `addtime`, `expiratedtime`) VALUES (3, 1745029386458, '999', 'yonghu', '用户', 't9iwx4wzhn5m0qjyqiaxacrgr6cwsxpj', '2025-04-19 10:23:25', '2025-04-19 13:38:15');
INSERT INTO `token` (`id`, `userid`, `username`, `tablename`, `role`, `token`, `addtime`, `expiratedtime`) VALUES (4, 19, '999', 'yonghu', '用户', 'wvk7pz6zzxqvd311rfjwem48954knhcu', '2025-04-19 12:40:11', '2025-10-16 20:28:27');
COMMIT;

-- ----------------------------
-- Table structure for tousuxinxi
-- ----------------------------
DROP TABLE IF EXISTS `tousuxinxi`;
CREATE TABLE `tousuxinxi` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `tousubianhao` varchar(200) DEFAULT NULL COMMENT '投诉编号',
  `fangwumingcheng` varchar(200) DEFAULT NULL COMMENT '房屋名称',
  `fangdongzhanghao` varchar(200) DEFAULT NULL COMMENT '房东账号',
  `fangdongxingming` varchar(200) DEFAULT NULL COMMENT '房东姓名',
  `tousuneirong` longtext COMMENT '投诉内容',
  `tousushijian` datetime DEFAULT NULL COMMENT '投诉时间',
  `zhanghao` varchar(200) DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) DEFAULT NULL COMMENT '姓名',
  `sfsh` varchar(200) DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COMMENT '审核回复',
  PRIMARY KEY (`id`),
  UNIQUE KEY `tousubianhao` (`tousubianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=1745034029402 DEFAULT CHARSET=utf8mb3 COMMENT='投诉信息';

-- ----------------------------
-- Records of tousuxinxi
-- ----------------------------
BEGIN;
INSERT INTO `tousuxinxi` (`id`, `addtime`, `tousubianhao`, `fangwumingcheng`, `fangdongzhanghao`, `fangdongxingming`, `tousuneirong`, `tousushijian`, `zhanghao`, `xingming`, `sfsh`, `shhf`) VALUES (111, '2023-01-10 10:28:56', '1111111111', '房屋名称1', '房东账号1', '房东姓名1', '投诉内容1', '2023-01-10 10:28:56', '账号1', '姓名1', '是', '');
INSERT INTO `tousuxinxi` (`id`, `addtime`, `tousubianhao`, `fangwumingcheng`, `fangdongzhanghao`, `fangdongxingming`, `tousuneirong`, `tousushijian`, `zhanghao`, `xingming`, `sfsh`, `shhf`) VALUES (112, '2023-01-10 10:28:56', '2222222222', '房屋名称2', '房东账号2', '房东姓名2', '投诉内容2', '2023-01-10 10:28:56', '账号2', '姓名2', '是', '');
INSERT INTO `tousuxinxi` (`id`, `addtime`, `tousubianhao`, `fangwumingcheng`, `fangdongzhanghao`, `fangdongxingming`, `tousuneirong`, `tousushijian`, `zhanghao`, `xingming`, `sfsh`, `shhf`) VALUES (113, '2023-01-10 10:28:56', '3333333333', '房屋名称3', '房东账号3', '房东姓名3', '投诉内容3', '2023-01-10 10:28:56', '账号3', '姓名3', '是', '');
INSERT INTO `tousuxinxi` (`id`, `addtime`, `tousubianhao`, `fangwumingcheng`, `fangdongzhanghao`, `fangdongxingming`, `tousuneirong`, `tousushijian`, `zhanghao`, `xingming`, `sfsh`, `shhf`) VALUES (114, '2023-01-10 10:28:56', '4444444444', '房屋名称4', '房东账号4', '房东姓名4', '投诉内容4', '2023-01-10 10:28:56', '账号4', '姓名4', '是', '');
INSERT INTO `tousuxinxi` (`id`, `addtime`, `tousubianhao`, `fangwumingcheng`, `fangdongzhanghao`, `fangdongxingming`, `tousuneirong`, `tousushijian`, `zhanghao`, `xingming`, `sfsh`, `shhf`) VALUES (115, '2023-01-10 10:28:56', '5555555555', '房屋名称5', '房东账号5', '房东姓名5', '投诉内容5', '2023-01-10 10:28:56', '账号5', '姓名5', '是', '');
INSERT INTO `tousuxinxi` (`id`, `addtime`, `tousubianhao`, `fangwumingcheng`, `fangdongzhanghao`, `fangdongxingming`, `tousuneirong`, `tousushijian`, `zhanghao`, `xingming`, `sfsh`, `shhf`) VALUES (116, '2023-01-10 10:28:56', '6666666666', '房屋名称6', '房东账号6', '房东姓名6', '投诉内容6', '2023-01-10 10:28:56', '账号6', '姓名6', '是', '');
INSERT INTO `tousuxinxi` (`id`, `addtime`, `tousubianhao`, `fangwumingcheng`, `fangdongzhanghao`, `fangdongxingming`, `tousuneirong`, `tousushijian`, `zhanghao`, `xingming`, `sfsh`, `shhf`) VALUES (117, '2023-01-10 10:28:56', '7777777777', '房屋名称7', '房东账号7', '房东姓名7', '投诉内容7', '2023-01-10 10:28:56', '账号7', '姓名7', '是', '');
INSERT INTO `tousuxinxi` (`id`, `addtime`, `tousubianhao`, `fangwumingcheng`, `fangdongzhanghao`, `fangdongxingming`, `tousuneirong`, `tousushijian`, `zhanghao`, `xingming`, `sfsh`, `shhf`) VALUES (118, '2023-01-10 10:28:56', '8888888888', '房屋名称8', '房东账号8', '房东姓名8', '投诉内容8', '2023-01-10 10:28:56', '账号8', '姓名8', '是', '');
INSERT INTO `tousuxinxi` (`id`, `addtime`, `tousubianhao`, `fangwumingcheng`, `fangdongzhanghao`, `fangdongxingming`, `tousuneirong`, `tousushijian`, `zhanghao`, `xingming`, `sfsh`, `shhf`) VALUES (1745034029401, '2025-04-19 11:40:28', '1745034000994', '六九小区29号303', '', '王二小', '<p>111111111</p>', '2025-04-19 11:40:00', '999', 'afasdf', '待审核', '');
COMMIT;

-- ----------------------------
-- Table structure for users
-- ----------------------------
DROP TABLE IF EXISTS `users`;
CREATE TABLE `users` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `username` varchar(100) NOT NULL COMMENT '用户名',
  `password` varchar(100) NOT NULL COMMENT '密码',
  `role` varchar(100) DEFAULT '管理员' COMMENT '角色',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb3 COMMENT='用户表';

-- ----------------------------
-- Records of users
-- ----------------------------
BEGIN;
INSERT INTO `users` (`id`, `username`, `password`, `role`, `addtime`) VALUES (1, 'admin', 'admin', '管理员', '2023-01-10 10:28:56');
INSERT INTO `users` (`id`, `username`, `password`, `role`, `addtime`) VALUES (3, '1', '1', '工作人员', '2025-04-13 19:01:06');
COMMIT;

-- ----------------------------
-- Table structure for yonghu
-- ----------------------------
DROP TABLE IF EXISTS `yonghu`;
CREATE TABLE `yonghu` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `xingming` varchar(200) NOT NULL COMMENT '姓名',
  `xingbie` varchar(200) DEFAULT NULL COMMENT '性别',
  `youxiang` varchar(200) DEFAULT NULL COMMENT '邮箱',
  `shoujihaoma` varchar(200) DEFAULT NULL COMMENT '手机号码',
  `touxiang` longtext COMMENT '头像',
  `zhanghao` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT NULL COMMENT '账号',
  `mima` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT NULL COMMENT '密码',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=20 DEFAULT CHARSET=utf8mb3 COMMENT='用户';

-- ----------------------------
-- Records of yonghu
-- ----------------------------
BEGIN;
INSERT INTO `yonghu` (`id`, `addtime`, `xingming`, `xingbie`, `youxiang`, `shoujihaoma`, `touxiang`, `zhanghao`, `mima`) VALUES (11, '2025-04-04 12:40:35', '张伟', '男', 'zhang.wei@example.com', '13812345678', 'upload/yonghu_touxiang1.jpg', '111', '111');
INSERT INTO `yonghu` (`id`, `addtime`, `xingming`, `xingbie`, `youxiang`, `shoujihaoma`, `touxiang`, `zhanghao`, `mima`) VALUES (12, '2025-04-04 12:40:35', '李淑华', '女', 'lishuhua@mail.com', '13923456789', 'upload/yonghu_touxiang2.jpg', '222', '222');
INSERT INTO `yonghu` (`id`, `addtime`, `xingming`, `xingbie`, `youxiang`, `shoujihaoma`, `touxiang`, `zhanghao`, `mima`) VALUES (13, '2025-04-04 12:40:35', '王建国', '男', 'wangjianguo@workmail.cn', '15811223344', 'upload/yonghu_touxiang3.jpg', '333', '333');
INSERT INTO `yonghu` (`id`, `addtime`, `xingming`, `xingbie`, `youxiang`, `shoujihaoma`, `touxiang`, `zhanghao`, `mima`) VALUES (14, '2025-04-04 12:40:35', '陈晓芳', '女', 'chenxiaofang2023@hotmail.com', '15944556677', 'upload/yonghu_touxiang4.jpg', '444', '444');
INSERT INTO `yonghu` (`id`, `addtime`, `xingming`, `xingbie`, `youxiang`, `shoujihaoma`, `touxiang`, `zhanghao`, `mima`) VALUES (15, '2025-04-04 12:40:35', '周志强', '男', 'zhouzq@company.org', '13677889900', 'upload/yonghu_touxiang5.jpg', '555', '555');
INSERT INTO `yonghu` (`id`, `addtime`, `xingming`, `xingbie`, `youxiang`, `shoujihaoma`, `touxiang`, `zhanghao`, `mima`) VALUES (16, '2025-04-04 12:40:35', '林婉如', '女', 'linwanru@edu.cn', '13566778899', 'upload/yonghu_touxiang6.jpg', '666', '666');
INSERT INTO `yonghu` (`id`, `addtime`, `xingming`, `xingbie`, `youxiang`, `shoujihaoma`, `touxiang`, `zhanghao`, `mima`) VALUES (17, '2025-04-04 12:40:35', '赵立新', '男', 'zhaolx@tech.com', '13712344321', 'upload/yonghu_touxiang7.jpg', '777', '777');
INSERT INTO `yonghu` (`id`, `addtime`, `xingming`, `xingbie`, `youxiang`, `shoujihaoma`, `touxiang`, `zhanghao`, `mima`) VALUES (18, '2025-04-04 12:40:35', '吴雅婷', '女', 'wuyating@designlab.com', '13887654321', 'upload/yonghu_touxiang8.jpg', '888', '888');
INSERT INTO `yonghu` (`id`, `addtime`, `xingming`, `xingbie`, `youxiang`, `shoujihaoma`, `touxiang`, `zhanghao`, `mima`) VALUES (19, '2025-04-19 10:23:06', 'afasdf', '男', '12312@qq.com', '18089075678', NULL, '999', '999');
COMMIT;

SET FOREIGN_KEY_CHECKS = 1;
