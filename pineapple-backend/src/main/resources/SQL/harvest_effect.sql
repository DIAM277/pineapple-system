/*
 Navicat Premium Data Transfer

 Source Server         : LocalHost
 Source Server Type    : MySQL
 Source Server Version : 80034 (8.0.34)
 Source Host           : localhost:3306
 Source Schema         : pineapple_system

 Target Server Type    : MySQL
 Target Server Version : 80034 (8.0.34)
 File Encoding         : 65001

 Date: 30/08/2025 12:31:59
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for harvest_effect
-- ----------------------------
DROP TABLE IF EXISTS `harvest_effect`;
CREATE TABLE `harvest_effect`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `harvest_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '采收类名',
  `plant_total` int NULL DEFAULT NULL COMMENT '植株总数',
  `success_feed` int NULL DEFAULT NULL COMMENT '成功植株数量',
  `pick_success_rate` decimal(10, 2) NULL DEFAULT NULL COMMENT '采摘成功率',
  `conveyor_total` int NULL DEFAULT NULL COMMENT '输送植株总数',
  `success_conveyor` int NULL DEFAULT NULL COMMENT '成功输送植株数',
  `conveyor_success_rate` decimal(10, 2) NULL DEFAULT NULL COMMENT '输送成功率',
  `damage_total` int NULL DEFAULT NULL COMMENT '损伤植株数',
  `success_transport` int NULL DEFAULT NULL COMMENT '成功采运植株数',
  `harvest_damage_rate` decimal(10, 2) NULL DEFAULT NULL COMMENT '采损比率',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 16 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '采收效果表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of harvest_effect
-- ----------------------------
INSERT INTO `harvest_effect` VALUES (1, '番茄采收', 502, 480, 95.62, 480, 470, 97.92, 10, 470, 1.99, '2023-09-01 08:30:00', '2025-08-29 23:34:20');
INSERT INTO `harvest_effect` VALUES (2, '黄瓜采收', 450, 430, 95.56, 430, 420, 97.67, 10, 420, 2.22, '2023-09-01 09:15:00', '2023-09-01 09:15:00');
INSERT INTO `harvest_effect` VALUES (3, '青椒采收', 600, 570, 95.00, 570, 550, 96.49, 20, 550, 3.33, '2023-09-01 10:00:00', '2023-09-01 10:00:00');
INSERT INTO `harvest_effect` VALUES (4, '茄子采收', 350, 330, 94.29, 330, 320, 96.97, 10, 320, 2.86, '2023-09-01 10:45:00', '2023-09-01 10:45:00');
INSERT INTO `harvest_effect` VALUES (5, '草莓采收', 800, 760, 95.00, 760, 740, 97.37, 20, 740, 2.50, '2023-09-01 11:30:00', '2023-09-01 11:30:00');
INSERT INTO `harvest_effect` VALUES (6, '番茄采收', 520, 495, 95.19, 495, 485, 97.98, 10, 485, 2.88, '2023-09-02 08:30:00', '2023-09-02 08:30:00');
INSERT INTO `harvest_effect` VALUES (7, '黄瓜采收', 480, 460, 95.83, 460, 450, 97.83, 10, 450, 2.08, '2023-09-02 09:15:00', '2023-09-02 09:15:00');
INSERT INTO `harvest_effect` VALUES (8, '青椒采收', 580, 555, 95.69, 555, 540, 97.30, 15, 540, 2.59, '2023-09-02 10:00:00', '2023-09-02 10:00:00');
INSERT INTO `harvest_effect` VALUES (9, '茄子采收', 380, 360, 94.74, 360, 350, 97.22, 10, 350, 2.63, '2023-09-02 10:45:00', '2023-09-02 10:45:00');
INSERT INTO `harvest_effect` VALUES (10, '草莓采收', 820, 785, 95.73, 785, 770, 98.09, 15, 770, 1.83, '2023-09-02 11:30:00', '2023-09-02 11:30:00');
INSERT INTO `harvest_effect` VALUES (11, '番茄采收', 550, 525, 95.45, 525, 510, 97.14, 15, 510, 2.73, '2023-09-03 08:30:00', '2023-09-03 08:30:00');
INSERT INTO `harvest_effect` VALUES (12, '黄瓜采收', 500, 480, 96.00, 480, 470, 97.92, 10, 470, 2.00, '2023-09-03 09:15:00', '2023-09-03 09:15:00');
INSERT INTO `harvest_effect` VALUES (13, '青椒采收', 620, 590, 95.16, 590, 575, 97.46, 15, 575, 2.42, '2023-09-03 10:00:00', '2023-09-03 10:00:00');
INSERT INTO `harvest_effect` VALUES (14, '茄子采收', 400, 380, 95.00, 380, 370, 97.37, 10, 370, 2.50, '2023-09-03 10:45:00', '2023-09-03 10:45:00');
INSERT INTO `harvest_effect` VALUES (15, '草莓采收', 850, 820, 96.47, 820, 805, 98.17, 15, 805, 1.76, '2023-09-03 11:30:00', '2023-09-03 11:30:00');

SET FOREIGN_KEY_CHECKS = 1;
