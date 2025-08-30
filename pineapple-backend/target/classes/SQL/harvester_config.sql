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

 Date: 11/08/2025 16:13:24
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for harvester_config
-- ----------------------------
DROP TABLE IF EXISTS `harvester_config`;
CREATE TABLE `harvester_config`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `config_no` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '配置编号',
  `harvest_type` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '采收类名',
  `conveyor_angle` decimal(10, 2) NULL DEFAULT NULL COMMENT '输送链角度',
  `conveyor_speed` decimal(10, 2) NULL DEFAULT NULL COMMENT '输送链转速',
  `flexible_rod_speed` decimal(10, 2) NULL DEFAULT NULL COMMENT '柔性杆转速',
  `crawler_speed` decimal(10, 2) NULL DEFAULT NULL COMMENT '履带机前进速度',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '修改时间',
  `is_deleted` tinyint(1) NULL DEFAULT NULL COMMENT '1正常 0删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of harvester_config
-- ----------------------------
INSERT INTO `harvester_config` VALUES (7, 'CONF-202408001', '菠萝全自动采收', 30.00, 45.50, 60.00, 0.80, '2025-08-11 14:18:26', '2025-08-11 14:18:26', 1);
INSERT INTO `harvester_config` VALUES (8, 'CONF-202408002', '菠萝全自动采收', 32.50, 50.00, 65.00, 1.00, '2025-08-11 14:18:26', '2025-08-11 14:18:26', 1);
INSERT INTO `harvester_config` VALUES (9, 'CONF-202408003', '菠萝全自动采收', 29.00, 48.00, 58.50, 0.90, '2025-08-11 14:18:26', '2025-08-11 14:18:26', 1);
INSERT INTO `harvester_config` VALUES (10, 'CONF-202408004', '菠萝全自动采收', 31.00, 47.20, 62.30, 0.85, '2025-08-11 14:18:26', '2025-08-11 14:18:26', 1);
INSERT INTO `harvester_config` VALUES (11, 'CONF-202408005', '菠萝半自动化采收', 28.00, 35.00, 50.00, 0.60, '2025-08-11 14:18:26', '2025-08-11 14:18:26', 1);
INSERT INTO `harvester_config` VALUES (12, 'CONF-202408006', '菠萝半自动化采收', 25.00, 30.00, 45.00, 0.50, '2025-08-11 14:18:26', '2025-08-11 14:18:26', 1);
INSERT INTO `harvester_config` VALUES (13, 'CONF-202408007', '菠萝半自动化采收', 26.50, 32.80, 47.50, 0.55, '2025-08-11 14:18:26', '2025-08-11 14:18:26', 1);
INSERT INTO `harvester_config` VALUES (14, 'CONF-202408008', '菠萝半自动化采收', 27.00, 34.20, 49.00, 0.58, '2025-08-11 14:18:26', '2025-08-11 14:18:26', 1);
INSERT INTO `harvester_config` VALUES (15, 'CONF-202408009', '菠萝大果专用采收', 27.50, 38.00, 52.00, 0.65, '2025-08-11 14:18:26', '2025-08-11 14:18:26', 1);
INSERT INTO `harvester_config` VALUES (16, 'CONF-202408010', '菠萝小果专用采收', 24.00, 36.00, 54.00, 0.70, '2025-08-11 14:18:26', '2025-08-11 14:18:26', 1);
INSERT INTO `harvester_config` VALUES (17, 'CONF-202408011', '菠萝精品果采收', 22.00, 28.00, 42.00, 0.45, '2025-08-11 14:18:26', '2025-08-11 14:18:26', 1);
INSERT INTO `harvester_config` VALUES (18, 'CONF-202408012', '菠萝试验性采收', 40.00, 40.00, 55.00, 0.70, '2025-08-11 14:18:26', '2025-08-11 14:18:26', 0);
INSERT INTO `harvester_config` VALUES (19, 'CONF-202408013', '菠萝传统机械采收', 35.00, 55.00, 68.00, 1.10, '2025-08-11 14:18:26', '2025-08-11 14:18:26', 0);
INSERT INTO `harvester_config` VALUES (20, 'CONF-202408014', '菠萝试验性采收', 29.50, 42.00, 57.00, 0.75, '2025-08-11 14:18:26', '2025-08-11 14:18:26', 1);
INSERT INTO `harvester_config` VALUES (21, 'CONF-202408015', '菠萝低温环境采收', 33.00, 44.00, 61.00, 0.82, '2025-08-11 14:18:26', '2025-08-11 14:18:26', 1);

SET FOREIGN_KEY_CHECKS = 1;
