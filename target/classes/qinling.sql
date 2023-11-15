use qinling;

CREATE TABLE `customer`  (
                             `res_id` int(11) NOT NULL AUTO_INCREMENT,
                             `res_uid` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
                             `res_pwd` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
                             PRIMARY KEY (`res_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Compact;


drop table resource;
CREATE TABLE `resource`  (
                             `res_id` int(11) NOT NULL AUTO_INCREMENT,
                             `res_name` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
                             `res_intro` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
                             `res_image` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
                             PRIMARY KEY (`res_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Compact;
insert into qinling.resource(res_name, res_intro, res_image) values ('清姜峪','文明之源','res/static/img/yu1.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('磻溪峪', '磻溪梦幽', 'res/static/img/yu2.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('宝鸡峪', '峪大谓峡', 'res/static/img/yu3.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('茵香峪', '闻香知峪', 'res/static/img/yu4.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('晁峪', '天王谷', 'res/static/img/yu5.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('清水峪', '峪尚清 人尚贤', 'res/static/img/yu6.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('马峪', '马与尾', 'res/static/img/yu7.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('伐鱼峪', '神奇的传说', 'res/static/img/yu8.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('斜峪', '北斜南褒', 'res/static/img/yu9.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('韦（泥）峪', '伟人谷', 'res/static/img/yu10.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('沙峪', '悟净谷', 'res/static/img/yu11.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('赤峪', '霸王赤谷', 'res/static/img/yu12.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('西汤峪', '太白 太白', 'res/static/img/yu13.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('车峪', '竹富千车', 'res/static/img/yu14.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('塔峪', '巴贝尔之谜', 'res/static/img/yu15.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('西骆峪', '西骆望芒', 'res/static/img/yu16.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('㠇峪', '名僻位显', 'res/static/img/yu17.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('田峪', '田野歌声', 'res/static/img/yu18.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('耿峪', '富贵两足尊', 'res/static/img/yu19.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('闻仙峪', '楼观问仙', 'res/static/img/yu20.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('黑河芒峪', '芒水绕长安', 'res/static/img/yu21.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('甘峪', '甘河遇仙', 'res/static/img/yu1.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('栗峪', '大悲咒峪殇', 'res/static/img/yu1.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('皂峪', '重峦之美', 'res/static/img/yu1.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('涝峪', '潦水嫽矣', 'res/static/img/yu1.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('乌桑峪', '桑乌柏黄', 'res/static/img/yu1.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('太平峪', '太平花开', 'res/static/img/yu1.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('化羊峪', '终南第一游', 'res/static/img/yu1.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('高冠峪', '高冠瀑声', 'res/static/img/yu1.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('紫阁峪', '紫阁入渼陂', 'res/static/img/yu1.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('子午峪', '子午今昔别', 'res/static/img/yu1.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('沣峪', '沣水叩谷神', 'res/static/img/yu1.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('白道峪', '白·红·蓝', 'res/static/img/yu1.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('库峪', '铁武当', 'res/static/img/yu1.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('抱龙、天子、扯袍峪', '龙绕天子', 'res/static/img/yu1.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('祥峪', '“阿”字符', 'res/static/img/yu1.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('石砭峪', '石：镜·鳖·砭', 'res/static/img/yu1.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('大峪', '大峪在右', 'res/static/img/yu1.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('小峪', '小峪不小', 'res/static/img/yu1.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('太乙峪', '翠华开太乙', 'res/static/img/yu1.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('倒沟峪', '灞桥别柳', 'res/static/img/yu1.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('辋峪','网与川','res/static/img/yu2.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('稠峪、峒峪','山若峪','res/static/img/yu3.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('蓝桥峪','蓝桥遗梦','res/static/img/yu5.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('流峪','动态之美','res/static/img/yu6.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('清峪','香格里拉','res/static/img/yu7.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('岱峪','泰山谷','res/static/img/yu8.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('东汤峪','石门泉暖','res/static/img/yu9.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('土门峪','泠水过土门','res/static/img/yu10.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('龙峪','临潼：龙河与戏河','res/static/img/yu11.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('箭峪','赤水：箭峪与涧峪','res/static/img/yu12.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('小敷峪','潜龙谷','res/static/img/yu13.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('石堤峪','双石道','res/static/img/yu14.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('桥峪','符水遇仙','res/static/img/yu15.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('湭峪','湭河奓峪','res/static/img/yu16.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('华山峪','民族DNA','res/static/img/yu17.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('黄甫峪','魅力黄栌子','res/static/img/yu18.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('瓮峪','峪口若瓮','res/static/img/yu19.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('罗敷峪','美女与官吏','res/static/img/yu20.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('蒲峪','甜甜根','res/static/img/yu21.jpg');
insert into qinling.resource(res_name, res_intro, res_image) values ('仙峪','兄弟谷','res/static/img/yu22.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('方山峪', '天成四方', 'res/static/img/yu2.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('牛心峪', '丹心谷', 'res/static/img/yu3.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('竹峪', '汗青', 'res/static/img/yu4.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('文仙峪', '文武话仙峪', 'res/static/img/yu5.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('潼峪', '走向潼关', 'res/static/img/yu6.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('蒿岔峪', '黄蒿通灵', 'res/static/img/yu7.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('麻峪', '麻狼草与黄金', 'res/static/img/yu8.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('太峪', '金刚杵', 'res/static/img/yu9.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('善车峪', '善意之讳', 'res/static/img/yu10.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('东桐峪', '黄金富集区', 'res/static/img/yu11.jpg');
INSERT INTO qinling.resource(res_name, res_intro, res_image) VALUES ('西峪', '天下之道', 'res/static/img/yu12.jpg');
