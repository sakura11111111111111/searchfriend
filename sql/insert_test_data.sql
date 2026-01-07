-- 测试数据插入脚本
SET NAMES utf8mb4;

-- 插入3个用户（密码都是123456，加密方式：MD5('niuma' + password)）
INSERT INTO user (username, userAccount, avatarUrl, gender, userPassword, phone, profile, tags, userRole, planetCode) VALUES
('张三', 'zhangsan', 'https://xingqiu-tuchuang-1256524210.cos.ap-shanghai.myqcloud.com/359/morentoux.png', 1, MD5(CONCAT('niuma', '12345678')), '13800138001', 'Java开发工程师，热爱编程', '["Java","Spring","MySQL"]', 0, '10001'),
('李四', 'lisi', 'https://xingqiu-tuchuang-1256524210.cos.ap-shanghai.myqcloud.com/359/morentoux.png', 0, MD5(CONCAT('niuma', '12345678')), '13800138002', '前端开发，喜欢Vue和React', '["Vue","React","TypeScript"]', 0, '10002'),
('管理员', 'admin', 'https://xingqiu-tuchuang-1256524210.cos.ap-shanghai.myqcloud.com/359/morentoux.png', 1, MD5(CONCAT('niuma', '12345678')), '13800138000', '系统管理员', '["全栈","运维"]', 1, '00001');

-- 插入2个队伍（由用户1和用户3创建）
INSERT INTO team (name, description, announce, avatarUrl, maxNum, expireTime, userId, status, password) VALUES
('Java学习小组', '一起学习Java和Spring Boot', '欢迎所有Java爱好者加入！每周六晚8点线上讨论', 'https://xingqiu-tuchuang-1256524210.cos.ap-shanghai.myqcloud.com/359/morentoux.png', 10, '2025-12-31 23:59:59', 1, 0, NULL),
('全栈开发团队', '前后端一起搞，私密队伍需密码', '加入请先联系管理员', 'https://xingqiu-tuchuang-1256524210.cos.ap-shanghai.myqcloud.com/359/morentoux.png', 5, '2025-06-30 23:59:59', 3, 2, 'team123');

-- 插入用户-队伍关系（用户加入队伍）
INSERT INTO user_team (userId, teamId, joinTime) VALUES
(1, 1, NOW()),  -- 张三加入Java学习小组（创建者）
(2, 1, NOW()),  -- 李四加入Java学习小组
(3, 2, NOW()),  -- 管理员加入全栈开发团队（创建者）
(1, 2, NOW());  -- 张三也加入全栈开发团队

-- 插入即时通讯消息
INSERT INTO im (uid, toId, username, avatarUrl, profile, text, img) VALUES
(1, 1, '张三', 'https://xingqiu-tuchuang-1256524210.cos.ap-shanghai.myqcloud.com/359/morentoux.png', 'Java开发工程师', '大家好，欢迎加入Java学习小组！', NULL),
(2, 1, '李四', 'https://xingqiu-tuchuang-1256524210.cos.ap-shanghai.myqcloud.com/359/morentoux.png', '前端开发', '你们好！我是前端开发，希望能学习一些后端知识', NULL),
(3, 2, '管理员', 'https://xingqiu-tuchuang-1256524210.cos.ap-shanghai.myqcloud.com/359/morentoux.png', '系统管理员', '全栈团队开始招人了，有兴趣的联系我', NULL),
(-1, 1, '系统消息', NULL, NULL, '欢迎新成员加入群聊！', NULL);
