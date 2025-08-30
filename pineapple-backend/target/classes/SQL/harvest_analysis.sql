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

 Date: 11/08/2025 16:13:18
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for harvest_analysis
-- ----------------------------
DROP TABLE IF EXISTS `harvest_analysis`;
CREATE TABLE `harvest_analysis`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `harvest_batch` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '采收批次',
  `device_no` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '设备编号',
  `total_harvest` decimal(10, 2) NULL DEFAULT NULL COMMENT '总采收量kg',
  `avg_harvest_efficiency` decimal(10, 2) NULL DEFAULT NULL COMMENT '平均采收效率',
  `fault_count` int(0) NULL DEFAULT NULL COMMENT '故障次数',
  `harvest_trend` tinyint(1) NULL DEFAULT NULL COMMENT '采收趋势 1上升 2平稳 3下降',
  `yield_interval` tinyint(1) NULL DEFAULT NULL COMMENT '产量区间 1高产 2中产 3低产',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of harvest_analysis
-- ----------------------------
INSERT INTO `harvest_analysis` VALUES (1, 'BATCH-202408-001', 'DEVICE-001', 850.50, 425.25, 0, 1, 2, '2025-08-11 15:09:11', '2025-08-11 15:09:11');
INSERT INTO `harvest_analysis` VALUES (2, 'BATCH-202408-002', 'DEVICE-001', 920.30, 417.91, 1, 1, 2, '2025-08-11 15:09:11', '2025-08-11 15:09:11');
INSERT INTO `harvest_analysis` VALUES (3, 'BATCH-202408-003', 'DEVICE-001', 780.70, 425.89, 0, 3, 2, '2025-08-11 15:09:11', '2025-08-11 15:09:11');
INSERT INTO `harvest_analysis` VALUES (4, 'BATCH-202408-004', 'DEVICE-001', 650.20, 414.49, 2, 3, 3, '2025-08-11 15:09:11', '2025-08-11 15:09:11');
INSERT INTO `harvest_analysis` VALUES (5, 'BATCH-202408-012', 'DEVICE-001', 950.80, 396.17, 0, 1, 2, '2025-08-11 15:09:11', '2025-08-11 15:09:11');
INSERT INTO `harvest_analysis` VALUES (6, 'BATCH-202408-015', 'DEVICE-001', 820.70, 393.94, 1, 2, 2, '2025-08-11 15:09:11', '2025-08-11 15:09:11');
INSERT INTO `harvest_analysis` VALUES (7, 'BATCH-202408-005', 'DEVICE-002', 1050.80, 420.32, 0, 1, 1, '2025-08-11 15:09:11', '2025-08-11 15:09:11');
INSERT INTO `harvest_analysis` VALUES (8, 'BATCH-202408-006', 'DEVICE-002', 980.50, 420.21, 0, 3, 1, '2025-08-11 15:09:11', '2025-08-11 15:09:11');
INSERT INTO `harvest_analysis` VALUES (9, 'BATCH-202408-007', 'DEVICE-002', 820.30, 393.74, 1, 2, 2, '2025-08-11 15:09:11', '2025-08-11 15:09:11');
INSERT INTO `harvest_analysis` VALUES (10, 'BATCH-202408-008', 'DEVICE-002', 750.10, 394.79, 0, 3, 2, '2025-08-11 15:09:11', '2025-08-11 15:09:11');
INSERT INTO `harvest_analysis` VALUES (11, 'BATCH-202408-013', 'DEVICE-002', 880.40, 415.54, 1, 1, 2, '2025-08-11 15:09:11', '2025-08-11 15:09:11');
INSERT INTO `harvest_analysis` VALUES (12, 'BATCH-202408-009', 'DEVICE-003', 680.40, 408.24, 0, 1, 3, '2025-08-11 15:09:11', '2025-08-11 15:09:11');
INSERT INTO `harvest_analysis` VALUES (13, 'BATCH-202408-010', 'DEVICE-003', 720.60, 411.77, 0, 1, 3, '2025-08-11 15:09:11', '2025-08-11 15:09:11');
INSERT INTO `harvest_analysis` VALUES (14, 'BATCH-202408-011', 'DEVICE-003', 590.20, 393.47, 1, 3, 3, '2025-08-11 15:09:11', '2025-08-11 15:09:11');
INSERT INTO `harvest_analysis` VALUES (15, 'BATCH-202408-014', 'DEVICE-003', 760.30, 399.63, 0, 2, 3, '2025-08-11 15:09:11', '2025-08-11 15:09:11');

SET FOREIGN_KEY_CHECKS = 1;
