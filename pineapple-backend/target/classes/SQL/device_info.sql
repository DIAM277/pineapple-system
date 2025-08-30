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

 Date: 11/08/2025 16:13:09
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for device_info
-- ----------------------------
DROP TABLE IF EXISTS `device_info`;
CREATE TABLE `device_info`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `device_no` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '设备编号',
  `device_name` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `online_status` tinyint(1) NULL DEFAULT NULL COMMENT '在线状态 1在线 0离线',
  `running_status` tinyint(1) NULL DEFAULT NULL COMMENT '运行状态 0空闲 1工作 2维护 3故障',
  `battery` decimal(5, 2) NULL DEFAULT NULL COMMENT '电量',
  `oil_consumption` decimal(10, 2) NULL DEFAULT NULL COMMENT '油耗量',
  `work_duration` int(0) NULL DEFAULT NULL COMMENT '工作时长',
  `last_online_time` datetime(0) NULL DEFAULT NULL COMMENT '最后上线时间',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of device_info
-- ----------------------------
INSERT INTO `device_info` VALUES (1, 'D2024001', '菠萝采收机A', 1, 1, 85.20, NULL, 120, '2025-08-11 09:00:00', '2025-08-11 15:36:11', '2025-08-11 15:36:11');
INSERT INTO `device_info` VALUES (2, 'D2024002', '菠萝采收机B', 1, 0, NULL, 12.50, 0, '2025-08-11 08:30:00', '2025-08-11 15:36:11', '2025-08-11 15:36:11');
INSERT INTO `device_info` VALUES (3, 'D2024003', '菠萝采收机C', 1, 2, 72.80, NULL, 90, '2025-08-11 08:15:00', '2025-08-11 15:36:11', '2025-08-11 15:36:11');
INSERT INTO `device_info` VALUES (4, 'D2024004', '菠萝采收机D', 1, 3, NULL, 8.20, 60, '2025-08-11 07:45:00', '2025-08-11 15:36:11', '2025-08-11 15:36:11');
INSERT INTO `device_info` VALUES (5, 'D2024005', '菠萝采收机E', 0, 0, 45.50, NULL, 0, '2025-08-10 16:00:00', '2025-08-11 15:36:11', '2025-08-11 15:36:11');
INSERT INTO `device_info` VALUES (6, 'D2024006', '菠萝采收机F', 1, 1, NULL, 20.30, 150, '2025-08-11 09:15:00', '2025-08-11 15:36:11', '2025-08-11 15:36:11');
INSERT INTO `device_info` VALUES (7, 'D2024007', '菠萝采收机G', 1, 0, 20.10, NULL, 0, '2025-08-11 08:50:00', '2025-08-11 15:36:11', '2025-08-11 15:36:11');
INSERT INTO `device_info` VALUES (8, 'D2024008', '菠萝采收机H', 1, 2, NULL, 5.60, 30, '2025-08-11 08:20:00', '2025-08-11 15:36:11', '2025-08-11 15:36:11');
INSERT INTO `device_info` VALUES (9, 'D2024009', '菠萝采收机I', 1, 3, 35.70, NULL, 45, '2025-08-11 07:30:00', '2025-08-11 15:36:11', '2025-08-11 15:36:11');
INSERT INTO `device_info` VALUES (10, 'D2024010', '菠萝采收机J', 0, 0, NULL, 0.00, 0, '2025-08-10 14:00:00', '2025-08-11 15:36:11', '2025-08-11 15:36:11');
INSERT INTO `device_info` VALUES (11, 'D2024011', '菠萝采收机K', 1, 1, 60.30, NULL, 180, '2025-08-11 09:30:00', '2025-08-11 15:36:11', '2025-08-11 15:36:11');
INSERT INTO `device_info` VALUES (12, 'D2024012', '菠萝采收机L', 1, 0, NULL, 0.00, 0, '2025-08-11 09:20:00', '2025-08-11 15:36:11', '2025-08-11 15:36:11');
INSERT INTO `device_info` VALUES (13, 'D2024013', '菠萝采收机M', 1, 2, 55.90, NULL, 60, '2025-08-11 08:40:00', '2025-08-11 15:36:11', '2025-08-11 15:36:11');
INSERT INTO `device_info` VALUES (14, 'D2024014', '菠萝采收机N', 1, 3, NULL, 30.10, 20, '2025-08-11 07:50:00', '2025-08-11 15:36:11', '2025-08-11 15:36:11');
INSERT INTO `device_info` VALUES (16, 'TEST001', '菠萝采收机TEST', 0, 2, 11.20, 110.00, 120, '2025-08-11 09:00:00', '2025-08-11 15:40:36', '2025-08-11 15:42:34');

SET FOREIGN_KEY_CHECKS = 1;
