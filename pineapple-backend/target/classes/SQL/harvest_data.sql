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

 Date: 11/08/2025 16:13:21
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for harvest_data
-- ----------------------------
DROP TABLE IF EXISTS `harvest_data`;
CREATE TABLE `harvest_data`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `harvest_date` date NULL DEFAULT NULL COMMENT '采收日期',
  `harvest_batch` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '采收批次',
  `device_no` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '设备编号',
  `harvest_weight` decimal(10, 2) NULL DEFAULT NULL COMMENT '采收数量',
  `avg_fruit_weight` int(0) NULL DEFAULT NULL COMMENT '平均单果重',
  `harvest_duration` int(0) NULL DEFAULT NULL COMMENT '采收时长',
  `data_source` tinyint(1) NULL DEFAULT NULL COMMENT '数据来源 1自动 2手动',
  `data_status` tinyint(1) NULL DEFAULT NULL COMMENT '数据状态 1已上传 2已分析 3已完成',
  `operator` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '操作员',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of harvest_data
-- ----------------------------
INSERT INTO `harvest_data` VALUES (1, '2024-08-01', 'BATCH-202408-001', 'DEVICE-001', 850.50, 1250, 120, 1, 3, '张三', '2025-08-11 14:50:25', '2025-08-11 14:50:25');
INSERT INTO `harvest_data` VALUES (2, '2024-08-02', 'BATCH-202408-002', 'DEVICE-001', 920.30, 1320, 135, 1, 3, '张三', '2025-08-11 14:50:25', '2025-08-11 14:50:25');
INSERT INTO `harvest_data` VALUES (3, '2024-08-03', 'BATCH-202408-003', 'DEVICE-001', 780.70, 1180, 110, 1, 2, '李四', '2025-08-11 14:50:25', '2025-08-11 14:50:25');
INSERT INTO `harvest_data` VALUES (4, '2024-08-04', 'BATCH-202408-004', 'DEVICE-001', 650.20, 1210, 95, 2, 1, '王五', '2025-08-11 14:50:25', '2025-08-11 14:50:25');
INSERT INTO `harvest_data` VALUES (5, '2024-08-01', 'BATCH-202408-005', 'DEVICE-002', 1050.80, 1420, 150, 1, 3, '赵六', '2025-08-11 14:50:25', '2025-08-11 14:50:25');
INSERT INTO `harvest_data` VALUES (6, '2024-08-02', 'BATCH-202408-006', 'DEVICE-002', 980.50, 1380, 140, 1, 3, '赵六', '2025-08-11 14:50:25', '2025-08-11 14:50:25');
INSERT INTO `harvest_data` VALUES (7, '2024-08-03', 'BATCH-202408-007', 'DEVICE-002', 820.30, 1290, 125, 1, 2, '钱七', '2025-08-11 14:50:25', '2025-08-11 14:50:25');
INSERT INTO `harvest_data` VALUES (8, '2024-08-04', 'BATCH-202408-008', 'DEVICE-002', 750.10, 1240, 115, 2, 1, '孙八', '2025-08-11 14:50:25', '2025-08-11 14:50:25');
INSERT INTO `harvest_data` VALUES (9, '2024-08-01', 'BATCH-202408-009', 'DEVICE-003', 680.40, 1150, 100, 1, 3, '周九', '2025-08-11 14:50:25', '2025-08-11 14:50:25');
INSERT INTO `harvest_data` VALUES (10, '2024-08-02', 'BATCH-202408-010', 'DEVICE-003', 720.60, 1190, 105, 1, 3, '周九', '2025-08-11 14:50:25', '2025-08-11 14:50:25');
INSERT INTO `harvest_data` VALUES (11, '2024-08-03', 'BATCH-202408-011', 'DEVICE-003', 590.20, 1120, 90, 1, 2, '吴十', '2025-08-11 14:50:25', '2025-08-11 14:50:25');
INSERT INTO `harvest_data` VALUES (12, '2024-08-05', 'BATCH-202408-012', 'DEVICE-001', 950.80, 1350, 145, 1, 1, '张三', '2025-08-11 14:50:25', '2025-08-11 14:50:25');
INSERT INTO `harvest_data` VALUES (13, '2024-08-05', 'BATCH-202408-013', 'DEVICE-002', 880.40, 1280, 130, 2, 2, '赵六', '2025-08-11 14:50:25', '2025-08-11 14:50:25');
INSERT INTO `harvest_data` VALUES (14, '2024-08-06', 'BATCH-202408-014', 'DEVICE-003', 760.30, 1220, 115, 1, 3, '周九', '2025-08-11 14:50:25', '2025-08-11 14:50:25');
INSERT INTO `harvest_data` VALUES (15, '2024-08-06', 'BATCH-202408-015', 'DEVICE-001', 820.70, 1290, 125, 2, 1, '李四', '2025-08-11 14:50:25', '2025-08-11 14:50:25');

SET FOREIGN_KEY_CHECKS = 1;
