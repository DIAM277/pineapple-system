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

 Date: 11/08/2025 16:13:27
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for report_export
-- ----------------------------
DROP TABLE IF EXISTS `report_export`;
CREATE TABLE `report_export`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `report_no` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '报表编号',
  `report_name` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '报表名称',
  `report_type` tinyint(1) NULL DEFAULT NULL COMMENT '报表类型 1采收日报 2采收周报 3采收月报 4设备状态报表 5故障统计报表 6产量统计报表 7效率分析报表 8自定义报表',
  `exporter` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '导出人',
  `data_scope` tinyint(1) NULL DEFAULT NULL COMMENT '数据范围 1全部数据 2选中数据 3自定义范围',
  `export_status` tinyint(1) NULL DEFAULT NULL COMMENT '导出状态 1已导出 2导出失败',
  `export_format` tinyint(1) NULL DEFAULT NULL COMMENT '导出格式 1.PDF 2.Excel 3.CSV 4.Word',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `export_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '导出时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of report_export
-- ----------------------------
INSERT INTO `report_export` VALUES (1, 'REP-202508001', '8月1日采收日报', 1, '张三', 1, 1, 2, '2025-08-01 18:00:00', '2025-08-01 18:01:20');
INSERT INTO `report_export` VALUES (2, 'REP-202508002', '8月2日采收日报', 1, '张三', 1, 1, 2, '2025-08-02 18:30:00', '2025-08-02 18:31:45');
INSERT INTO `report_export` VALUES (3, 'REP-202508003', '8月3日采收日报', 1, '李四', 2, 1, 1, '2025-08-03 17:45:00', '2025-08-03 17:46:10');
INSERT INTO `report_export` VALUES (4, 'REP-202508004', '8月4日采收日报', 1, '李四', 3, 2, 2, '2025-08-04 19:00:00', '2025-08-04 19:05:30');
INSERT INTO `report_export` VALUES (5, 'REP-202508005', '8月第一周采收周报', 2, '王五', 1, 1, 2, '2025-08-07 16:30:00', '2025-08-07 16:32:15');
INSERT INTO `report_export` VALUES (6, 'REP-202507001', '7月采收月报', 3, '赵六', 1, 1, 3, '2025-08-01 10:00:00', '2025-08-01 10:03:40');
INSERT INTO `report_export` VALUES (7, 'REP-202506001', '6月采收月报', 3, '赵六', 3, 1, 1, '2025-07-01 09:30:00', '2025-07-01 09:32:50');
INSERT INTO `report_export` VALUES (8, 'REP-202508006', '8月第一周设备状态报表', 4, '钱七', 1, 1, 2, '2025-08-07 14:00:00', '2025-08-07 14:01:30');
INSERT INTO `report_export` VALUES (9, 'REP-202508007', '8月设备故障统计报表', 5, '钱七', 2, 1, 2, '2025-08-10 15:20:00', '2025-08-10 15:22:10');
INSERT INTO `report_export` VALUES (10, 'REP-202508008', '设备故障统计报表', 5, '孙八', 3, 2, 1, '2025-08-10 16:00:00', '2025-08-10 16:03:20');
INSERT INTO `report_export` VALUES (11, 'REP-202508009', '8月上半月产量统计报表', 6, '周九', 1, 1, 3, '2025-08-15 11:00:00', '2025-08-15 11:02:40');
INSERT INTO `report_export` VALUES (12, 'REP-202508010', '采收效率分析报表', 7, '吴十', 1, 1, 2, '2025-08-09 10:30:00', '2025-08-09 10:33:10');
INSERT INTO `report_export` VALUES (13, 'REP-202508011', '设备效率对比分析', 7, '吴十', 2, 1, 1, '2025-08-10 11:15:00', '2025-08-10 11:16:50');
INSERT INTO `report_export` VALUES (14, 'REP-202508012', '菠萝采收季度分析', 8, '张三', 3, 1, 2, '2025-08-05 14:20:00', '2025-08-05 14:25:30');
INSERT INTO `report_export` VALUES (15, 'REP-202508013', '设备维护成本分析', 8, '赵六', 3, 2, 3, '2025-08-08 13:40:00', '2025-08-08 13:44:10');

SET FOREIGN_KEY_CHECKS = 1;
