/*
 Navicat Premium Dump SQL

 Source Server         : docker镜像数据库
 Source Server Type    : MySQL
 Source Server Version : 80030 (8.0.30)
 Source Host           : 192.168.58.161:3306
 Source Schema         : bi_db

 Target Server Type    : MySQL
 Target Server Version : 80030 (8.0.30)
 File Encoding         : 65001

 Date: 15/01/2026 15:42:13
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for chart
-- ----------------------------
DROP TABLE IF EXISTS `chart`;
CREATE TABLE `chart`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '图表名称',
  `goal` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '分析目标',
  `chart_data` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '图表数据',
  `chart_type` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '图表类型',
  `gen_chart` json NULL COMMENT '生成的图表数据',
  `gen_result` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '生成的分析结论',
  `status` tinyint NOT NULL DEFAULT 0 COMMENT '图表状态：0-等待中，1-运行中，2-成功，3-失败\'\r\n',
  `exec_message` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '执行信息',
  `user_id` bigint NULL DEFAULT NULL COMMENT '绑定的用户id',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_delete` tinyint NOT NULL DEFAULT 0 COMMENT '是否删除（0-未删，1-已删）',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 31 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '图表信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of chart
-- ----------------------------
INSERT INTO `chart` VALUES (19, '网站折线图数据分析', '请帮我分析一下网站用户增长趋势', '日期,用户数\n1号,10\n2号,20\n3号,40\n4号,50\n5号,80\n6号,100\n7号,140\n8号,142\n', '折线图', '{\"grid\": {\"left\": \"3%\", \"right\": \"4%\", \"bottom\": \"3%\", \"containLabel\": true}, \"title\": {\"text\": \"网站用户增长趋势\"}, \"xAxis\": {\"data\": [\"1号\", \"2号\", \"3号\", \"4号\", \"5号\", \"6号\", \"7号\", \"8号\"], \"type\": \"category\"}, \"yAxis\": {\"type\": \"value\"}, \"legend\": {\"data\": [\"用户数\"]}, \"series\": [{\"data\": [10, 20, 40, 50, 80, 100, 140, 142], \"name\": \"用户数\", \"type\": \"line\", \"label\": {\"show\": true, \"position\": \"top\"}, \"stack\": \"total\", \"itemStyle\": {\"color\": \"#5470c6\"}}], \"tooltip\": {\"trigger\": \"axis\"}}', '从数据来看，网站用户数在1号到8号期间呈持续增长趋势。用户数从10增加到142，显示出稳定的增长态势。特别是从3号到7号，用户数增长较为显著，表明这段时间内网站的吸引力和用户参与度有所提高。', 2, NULL, 1, '2026-01-02 23:59:16', '2026-01-05 10:51:13', 0);
INSERT INTO `chart` VALUES (20, '网站柱状图数据分析', '请帮我分析一下网站用户增长趋势', '日期,用户数\n1号,10\n2号,20\n3号,40\n4号,50\n5号,80\n6号,100\n7号,140\n8号,142\n', '柱状图', '{\"grid\": {\"left\": \"3%\", \"right\": \"4%\", \"bottom\": \"3%\", \"containLabel\": true}, \"color\": [\"#5470C6\"], \"xAxis\": {\"data\": [\"1号\", \"2号\", \"3号\", \"4号\", \"5号\", \"6号\", \"7号\", \"8号\"], \"type\": \"category\"}, \"yAxis\": {\"type\": \"value\"}, \"series\": [{\"data\": [10, 20, 40, 50, 80, 100, 140, 142], \"name\": \"用户数\", \"type\": \"bar\"}], \"tooltip\": {\"trigger\": \"axis\"}}', '从数据可以看出，网站用户的数量在8天内持续增长，从1号的10人增加到8号的142人，整体呈现明显的上升趋势。', 2, NULL, 1, '2026-01-03 00:01:04', '2026-01-05 10:51:14', 0);
INSERT INTO `chart` VALUES (21, '网站饼图数据分析', '请帮我分析一下网站用户增长趋势', '日期,用户数\n1号,10\n2号,20\n3号,40\n4号,50\n5号,80\n6号,100\n7号,140\n8号,142\n', '饼图', '{\"color\": [\"#5470C6\", \"#91CC75\", \"#FAC858\", \"#EE6666\", \"#73C0DE\", \"#3BA272\", \"#FC8452\", \"#9A69BD\"], \"legend\": {\"data\": [\"用户数\"]}, \"series\": [{\"data\": [{\"name\": \"1号\", \"value\": 10}, {\"name\": \"2号\", \"value\": 20}, {\"name\": \"3号\", \"value\": 40}, {\"name\": \"4号\", \"value\": 50}, {\"name\": \"5号\", \"value\": 80}, {\"name\": \"6号\", \"value\": 100}, {\"name\": \"7号\", \"value\": 140}, {\"name\": \"8号\", \"value\": 142}], \"name\": \"用户数\", \"type\": \"pie\", \"radius\": \"50%\", \"emphasis\": {\"itemStyle\": {\"shadowBlur\": 10, \"shadowColor\": \"rgba(0, 0, 0, 0.5)\", \"shadowOffsetX\": 0}}}], \"tooltip\": {\"trigger\": \"item\"}}', '从数据来看，网站用户数量在8天内持续增长，从1号的10人增加到8号的142人，整体呈上升趋势。', 2, NULL, 1, '2026-01-03 00:01:55', '2026-01-05 21:10:52', 0);
INSERT INTO `chart` VALUES (22, '网站堆叠图数据分析', '请帮我分析一下网站用户增长趋势', '日期,用户数\n1号,10\n2号,20\n3号,40\n4号,50\n5号,80\n6号,100\n7号,140\n8号,142\n', '堆叠图', '{\"grid\": {\"left\": \"3%\", \"right\": \"4%\", \"bottom\": \"3%\", \"containLabel\": true}, \"title\": {\"text\": \"网站用户增长趋势\"}, \"xAxis\": {\"data\": [\"1号\", \"2号\", \"3号\", \"4号\", \"5号\", \"6号\", \"7号\", \"8号\"], \"type\": \"category\", \"axisTick\": {\"alignWithLabel\": true}}, \"yAxis\": {\"type\": \"value\"}, \"legend\": {\"data\": [\"用户数\"]}, \"series\": [{\"data\": [10, 20, 40, 50, 80, 100, 140, 142], \"name\": \"用户数\", \"type\": \"line\", \"stack\": \"总量\", \"smooth\": true, \"itemStyle\": {\"color\": \"#5470C6\"}}], \"tooltip\": {\"trigger\": \"axis\"}}', '从数据来看，网站用户的数量在1号到8号之间呈现持续增长的趋势。用户数从10增加到142，增长幅度较大，尤其是7号和8号之间的增长较为明显。这表明网站的用户吸引力在逐渐增强。', 2, NULL, 1, '2026-01-03 00:02:31', '2026-01-05 21:10:53', 0);
INSERT INTO `chart` VALUES (23, '网站雷达图数据分析', '请帮我分析一下网站用户增长趋势', '日期,用户数\n1号,10\n2号,20\n3号,40\n4号,50\n5号,80\n6号,100\n7号,140\n8号,142\n', '雷达图', '{\"color\": [\"#5470C6\"], \"radar\": {\"indicator\": [{\"max\": 150, \"name\": \"1号\"}, {\"max\": 150, \"name\": \"2号\"}, {\"max\": 150, \"name\": \"3号\"}, {\"max\": 150, \"name\": \"4号\"}, {\"max\": 150, \"name\": \"5号\"}, {\"max\": 150, \"name\": \"6号\"}, {\"max\": 150, \"name\": \"7号\"}, {\"max\": 150, \"name\": \"8号\"}]}, \"series\": [{\"data\": [{\"name\": \"1号\", \"value\": [10]}, {\"name\": \"2号\", \"value\": [20]}, {\"name\": \"3号\", \"value\": [40]}, {\"name\": \"4号\", \"value\": [50]}, {\"name\": \"5号\", \"value\": [80]}, {\"name\": \"6号\", \"value\": [100]}, {\"name\": \"7号\", \"value\": [140]}, {\"name\": \"8号\", \"value\": [142]}], \"name\": \"用户数\", \"type\": \"radar\", \"areaStyle\": {\"opacity\": 0.3}}], \"tooltip\": {\"trigger\": \"axis\"}}', '从数据可以看出，网站的用户数在8天内呈现持续增长趋势，从10人增长到142人。这种增长表明网站的吸引力和用户参与度正在逐步提升。', 2, NULL, 1, '2026-01-03 12:23:36', '2026-01-05 10:51:15', 0);
INSERT INTO `chart` VALUES (24, '网站折线图数据分析', '请帮我分析一下网站用户增长趋势', '日期,用户数\n1号,10\n2号,20\n3号,24\n4号,33\n5号,37\n', '折线图', '{\"grid\": {\"left\": \"3%\", \"right\": \"4%\", \"bottom\": \"3%\", \"containLabel\": true}, \"title\": {\"text\": \"网站用户增长趋势\"}, \"xAxis\": {\"data\": [\"1号\", \"2号\", \"3号\", \"4号\", \"5号\"], \"type\": \"category\"}, \"yAxis\": {\"type\": \"value\"}, \"series\": [{\"data\": [10, 20, 24, 33, 37], \"name\": \"用户数\", \"type\": \"line\", \"color\": \"#5470C6\"}], \"tooltip\": {\"trigger\": \"axis\"}}', '从数据可以看出，网站用户数在1号到5号之间持续增长。1号用户数为10，2号增加到20，3号达到24，4号进一步增长至33，5号达到37。整体呈上升趋势，表明用户数量在逐渐增加。', 2, NULL, 2, '2026-01-03 17:28:49', '2026-01-05 10:51:16', 0);
INSERT INTO `chart` VALUES (25, '网站柱状图数据分析', '请帮我分析一下网站用户增长趋势', '日期,用户数\n1号,10\n2号,20\n3号,24\n4号,33\n5号,37\n', '柱状图', '{\"title\": {\"text\": \"网站用户增长趋势\"}, \"xAxis\": {\"type\": \"category\"}, \"yAxis\": {\"type\": \"value\"}, \"series\": [{\"name\": \"用户数\", \"type\": \"bar\", \"color\": \"#5470c6\", \"encode\": {\"x\": \"日期\", \"y\": \"用户数\"}}], \"dataset\": {\"source\": [[\"日期\", \"用户数\"], [\"1号\", \"10\"], [\"2号\", \"20\"], [\"3号\", \"24\"], [\"4号\", \"33\"], [\"5号\", \"37\"]]}, \"tooltip\": {\"trigger\": \"axis\"}}', '从数据来看，网站用户数在1号到5号期间呈持续增长趋势。1号用户数为10，2号增加至20，3号达到24，4号增长至33，5号进一步增长至37。整体来看，用户数每天都在增加，表明网站的吸引力和用户活跃度在逐步提升。', 2, NULL, 1, '2026-01-04 11:07:07', '2026-01-05 21:10:58', 0);
INSERT INTO `chart` VALUES (26, '网站柱状图数据分析', '请帮我分析一下网站用户增长趋势', '日期,用户数\n1号,10\n2号,20\n3号,24\n4号,33\n5号,37\n', '柱状图', '{\"grid\": {\"left\": \"3%\", \"right\": \"4%\", \"bottom\": \"3%\", \"containLabel\": true}, \"title\": {\"text\": \"网站用户增长趋势\"}, \"xAxis\": {\"data\": [\"1号\", \"2号\", \"3号\", \"4号\", \"5号\"], \"type\": \"category\", \"axisTick\": {\"alignWithLabel\": true}}, \"yAxis\": {\"type\": \"value\"}, \"series\": [{\"data\": [10, 20, 24, 33, 37], \"name\": \"用户数\", \"type\": \"bar\", \"barWidth\": \"60%\", \"itemStyle\": {\"color\": \"#5470C6\"}}], \"tooltip\": {\"trigger\": \"axis\"}}', '从数据可以看出，网站用户的数量在1号到5号之间持续增长。1号有10个用户，2号增加到20个，3号达到24个，4号进一步增长到33个，5号则达到37个。整体来看，用户数量呈现出明显的上升趋势。', 2, NULL, 2, '2026-01-04 11:07:08', '2026-01-05 21:08:01', 0);
INSERT INTO `chart` VALUES (27, '网站数据分析', '请帮我分析一下网站用户增长趋势', '日期,用户数\n1号,10\n2号,20\n3号,24\n4号,33\n5号,37\n', '折线图', '{\"grid\": {\"left\": \"3%\", \"right\": \"4%\", \"bottom\": \"3%\", \"containLabel\": true}, \"title\": {\"text\": \"网站用户增长趋势\"}, \"xAxis\": {\"data\": [\"1号\", \"2号\", \"3号\", \"4号\", \"5号\"], \"type\": \"category\"}, \"yAxis\": {\"type\": \"value\"}, \"series\": [{\"data\": [10, 20, 24, 33, 37], \"name\": \"用户数\", \"type\": \"line\", \"stack\": \"total\", \"itemStyle\": {\"color\": \"#5470C6\"}}], \"tooltip\": {\"trigger\": \"axis\"}}', '从数据可以看出，网站用户数在1号到5号期间呈现出逐渐上升的趋势。具体来看，用户数从1号的10人增加到5号的37人，增长幅度较大，表明网站用户数量在持续增长。', 2, NULL, 1, '2026-01-05 21:15:01', '2026-01-05 21:15:02', 0);
INSERT INTO `chart` VALUES (28, '网站柱状图数据分析', '请帮我分析一下网站用户增长趋势', '日期,用户数\n1号,10\n2号,20\n3号,24\n4号,33\n5号,37\n', '柱状图', '{\"grid\": {\"left\": \"3%\", \"right\": \"4%\", \"bottom\": \"3%\", \"containLabel\": true}, \"title\": {\"text\": \"网站用户增长趋势\"}, \"xAxis\": {\"data\": [\"1号\", \"2号\", \"3号\", \"4号\", \"5号\"], \"type\": \"category\"}, \"yAxis\": {\"type\": \"value\"}, \"series\": [{\"data\": [10, 20, 24, 33, 37], \"name\": \"用户数\", \"type\": \"bar\", \"color\": \"#5470c6\"}], \"tooltip\": {\"trigger\": \"axis\"}}', '从数据来看，网站用户的数量在1号到5号期间呈现持续增长的趋势。用户数从1号的10人增加到5号的37人，整体增长了270%。这表明网站的吸引力和用户参与度在逐渐提升。', 2, NULL, 1, '2026-01-05 21:18:44', '2026-01-05 21:25:58', 0);
INSERT INTO `chart` VALUES (29, '网站饼状图数据分析', '请帮我分析一下网站用户增长趋势', '日期,用户数\n1号,10\n2号,20\n3号,24\n4号,33\n5号,37\n', '饼图', '{\"title\": {\"text\": \"网站用户增长趋势\"}, \"legend\": {\"data\": [\"用户数\"]}, \"series\": [{\"data\": [{\"name\": \"1号\", \"value\": 10}, {\"name\": \"2号\", \"value\": 20}, {\"name\": \"3号\", \"value\": 24}, {\"name\": \"4号\", \"value\": 33}, {\"name\": \"5号\", \"value\": 37}], \"name\": \"用户数\", \"type\": \"pie\", \"color\": [\"#5470c6\", \"#91cc75\", \"#fac858\", \"#ee6666\", \"#73c0c0\"], \"radius\": \"50%\"}], \"tooltip\": {\"trigger\": \"item\"}}', '从数据来看，网站用户数量在1号到5号期间持续增长。1号有10名用户，2号增加到20名，3号达到24名，4号增长至33名，5号则达到37名。整体呈上升趋势，表明网站的用户吸引力在逐步增强。', 2, NULL, 1, '2026-01-05 21:21:41', '2026-01-05 21:21:44', 0);
INSERT INTO `chart` VALUES (30, '网站饼图数据分析', '请帮我分析一下网站用户增长趋势', '日期,用户数\n1号,10\n2号,20\n3号,24\n4号,33\n5号,37\n', '饼图', '{\"title\": {\"text\": \"网站用户增长趋势\"}, \"legend\": {\"data\": [\"用户数\"]}, \"series\": [{\"data\": [{\"name\": \"1号\", \"value\": 10}, {\"name\": \"2号\", \"value\": 20}, {\"name\": \"3号\", \"value\": 24}, {\"name\": \"4号\", \"value\": 33}, {\"name\": \"5号\", \"value\": 37}], \"name\": \"用户数\", \"type\": \"pie\", \"color\": [\"#5470c6\", \"#91cc75\", \"#fac858\", \"#ee6666\", \"#73c0de\"], \"radius\": \"50%\"}], \"tooltip\": {\"trigger\": \"item\"}}', '从数据来看，网站用户数量在1号到5号期间呈现逐渐增长的趋势。其中，5号的用户数最多，达到37人，而1号的用户数最少，为10人。整体上，用户数量在5天内增加了27人，增长幅度显著。', 2, NULL, 1, '2026-01-05 21:27:09', '2026-01-05 21:27:09', 0);

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `username` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '账号',
  `password` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '密码（BCrypt加密）',
  `nickname` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '昵称',
  `avatar_url` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '头像URL',
  `gender` tinyint NULL DEFAULT NULL COMMENT '性别：0-男，1-女，2-保密',
  `phone` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '手机号',
  `email` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
  `user_status` tinyint NOT NULL DEFAULT 0 COMMENT '状态：0-正常，1-禁用',
  `user_role` tinyint NOT NULL DEFAULT 0 COMMENT '用户角色：0-普通用户，1-管理员',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_delete` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_username`(`username` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of user
-- ----------------------------
INSERT INTO `user` VALUES (1, 'admin', 'e10adc3949ba59abbe56e057f20f883e', '野猪凌梦', 'https://user-center-www.oss-cn-beijing.aliyuncs.com/picture/2025/12/23694a082e8d0748593a0fce5c.jpg', 1, '13387453244', '2084626703@qq.com', 0, 1, '2025-12-10 19:30:24', '2025-12-23 11:10:39', 0);
INSERT INTO `user` VALUES (2, 'xiaomei', 'e10adc3949ba59abbe56e057f20f883e', 'qHAVXe', 'https://web-home-www.oss-cn-beijing.aliyuncs.com/easy-admin-images/2025/12/01/692cffd3a271cd0abb1a550d.png', 2, NULL, '2084626703@qq.com', 0, 0, '2025-12-12 09:08:28', '2026-01-03 17:26:37', 0);

SET FOREIGN_KEY_CHECKS = 1;
