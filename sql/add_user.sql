SET NAMES utf8mb4;
INSERT INTO user (username, userAccount, avatarUrl, gender, userPassword, phone, profile, tags, userRole, planetCode) 
VALUES ('测试用户', 'testuser', 'https://xingqiu-tuchuang-1256524210.cos.ap-shanghai.myqcloud.com/359/morentoux.png', 1, MD5(CONCAT('niuma', '12345678')), '13800138888', 'Java后端开发', '["Java","Spring","MySQL"]', 0, '10003');
