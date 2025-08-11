/*
 Navicat Premium Data Transfer

 Source Server         : 本地
 Source Server Type    : MySQL
 Source Server Version : 80031
 Source Host           : localhost:3306
 Source Schema         : pineapple_system

 Target Server Type    : MySQL
 Target Server Version : 80031
 File Encoding         : 65001

 Date: 11/08/2025 16:13:14
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for device_manage
-- ----------------------------
DROP TABLE IF EXISTS `device_manage`;
CREATE TABLE `device_manage`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `device_no` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '设备编号',
  `device_name` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `device_mode1` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '设备型号',
  `purchase_date` date NULL DEFAULT NULL COMMENT '购买日期',
  `service_life` int(0) NULL DEFAULT NULL COMMENT '使用年限',
  `device_status` tinyint(1) NULL DEFAULT NULL COMMENT '设备状态 1在用 2闲置 3维修 4报废',
  `maintain_status` tinyint(1) NULL DEFAULT NULL COMMENT '保养状态 1正常 2过期',
  `last_maintain_date` date NULL DEFAULT NULL COMMENT '上次保养时间',
  `next_maintain_date` date NULL DEFAULT NULL COMMENT '下次保养时间',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of device_manage
-- ----------------------------
INSERT INTO `device_manage` VALUES (1, 'D2024001', '菠萝采收机A', 'HX-2000', '2022-05-10', 5, 1, 1, '2025-06-15', '2025-09-15', '2025-08-11 15:49:32', '2025-08-11 15:49:32');
INSERT INTO `device_manage` VALUES (2, 'D2024002', '菠萝采收机B', 'HX-2000', '2022-06-15', 5, 1, 1, '2025-07-20', '2025-10-20', '2025-08-11 15:49:32', '2025-08-11 15:49:32');
INSERT INTO `device_manage` VALUES (3, 'D2024003', '菠萝采收机C', 'HX-3000', '2023-01-20', 5, 1, 1, '2025-08-05', '2025-11-05', '2025-08-11 15:49:32', '2025-08-11 15:49:32');
INSERT INTO `device_manage` VALUES (4, 'D2024004', '菠萝采收机D', 'HX-1500', '2021-11-05', 5, 1, 2, '2025-04-10', '2025-07-10', '2025-08-11 15:49:32', '2025-08-11 15:49:32');
INSERT INTO `device_manage` VALUES (5, 'D2024005', '菠萝采收机E', 'HX-3000', '2022-03-18', 5, 1, 2, '2025-03-20', '2025-06-20', '2025-08-11 15:49:32', '2025-08-11 15:49:32');
INSERT INTO `device_manage` VALUES (6, 'D2024006', '菠萝采收机F', 'HX-1500', '2020-08-12', 5, 2, 1, '2025-05-30', '2025-08-30', '2025-08-11 15:49:32', '2025-08-11 15:49:32');
INSERT INTO `device_manage` VALUES (7, 'D2024007', '菠萝采收机G', 'HX-2000', '2021-02-28', 5, 2, 2, '2025-01-15', '2025-04-15', '2025-08-11 15:49:32', '2025-08-11 15:49:32');
INSERT INTO `device_manage` VALUES (8, 'D2024008', '菠萝采收机H', 'HX-3000', '2022-09-05', 5, 3, 1, '2025-07-05', '2025-10-05', '2025-08-11 15:49:32', '2025-08-11 15:49:32');
INSERT INTO `device_manage` VALUES (9, 'D2024009', '菠萝采收机I', 'HX-2000', '2023-03-12', 5, 3, 2, '2025-02-20', '2025-05-20', '2025-08-11 15:49:32', '2025-08-11 15:49:32');
INSERT INTO `device_manage` VALUES (10, 'D2024010', '菠萝采收机J', 'HX-1000', '2018-05-20', 5, 4, 2, '2024-11-10', '2025-02-10', '2025-08-11 15:49:32', '2025-08-11 15:49:32');
INSERT INTO `device_manage` VALUES (11, 'D2024011', '菠萝采收机K', 'HX-1000', '2017-12-15', 5, 4, 2, '2024-09-05', '2024-12-05', '2025-08-11 15:49:32', '2025-08-11 15:49:32');
INSERT INTO `device_manage` VALUES (12, 'D2024012', '菠萝采收机L', 'HX-4000', '2025-01-10', 6, 1, 1, '2025-01-10', '2025-04-10', '2025-08-11 15:49:32', '2025-08-11 15:49:32');
INSERT INTO `device_manage` VALUES (13, 'D2024013', '菠萝采收机M', 'HX-4000', '2025-02-18', 6, 1, 1, '2025-02-18', '2025-05-18', '2025-08-11 15:49:32', '2025-08-11 15:49:32');
INSERT INTO `device_manage` VALUES (14, 'D2024014', '菠萝采收机N', 'HX-2000', '2020-07-05', 5, 1, 1, '2025-07-25', '2025-10-25', '2025-08-11 15:49:32', '2025-08-11 15:49:32');
INSERT INTO `device_manage` VALUES (15, 'D2024015', '菠萝采收机O', 'HX-3000', '2020-08-30', 5, 2, 1, '2025-08-01', '2025-11-01', '2025-08-11 15:49:32', '2025-08-11 15:49:32');

SET FOREIGN_KEY_CHECKS = 1;
