-- ----------------------------
-- TODO1 创建Mysql数据库和表，只需执行一次
-- ----------------------------
Create Database If Not Exists docter_manage Character Set utf8mb4 Collate utf8mb4_general_ci;
use docter_manage;

-- 先删表，确保重复执行脚本不报错
drop table if exists tb_chat;
drop table if exists tb_fmri;
drop table if exists tb_article;
drop table if exists tb_madrs;
drop table if exists tb_phq;
drop table if exists tb_cesd;
drop table if exists tb_doctorAdvice;
drop table if exists tb_patient;
drop table if exists tb_doctor;
drop table if exists tb_admin;

create table tb_admin (
    id varchar(255) comment '主键',
    username varchar(20) comment '用户名',
    password varchar(20) comment '密码',
    name varchar(12) comment '姓名',
    tele varchar(11) comment '电话',
    PRIMARY KEY (`id`)
)comment '管理员表';
-- 默认插入一条管理员 数据
insert into tb_admin (id,username,password) values('1234567890','1','1');
create table tb_doctor (
    id varchar(255) comment '主键',
    username varchar(20) comment '用户名',
    password varchar(20) comment '密码',
    name varchar(18) comment '姓名',
    gender varchar(10) comment '性别',
    tele varchar(11) comment '电话',
    numb varchar(32) comment '编号',
    age int comment '年龄',
    PRIMARY KEY (`id`)
)comment '医生表';
create table tb_patient (
    id varchar(255) comment '主键',
    username varchar(20) comment '用户名',
    password varchar(20) comment '密码',
    name varchar(18) comment '姓名',
    gender varchar(10) comment '性别',
    tele varchar(11) comment '电话',
    idnum varchar(18) comment '身份证',
    bingq varchar(255) comment '病情',
    PRIMARY KEY (`id`)
)comment '患者表';
create table tb_doctorAdvice (
    id varchar(255) comment '主键',
    doid varchar(255) comment '医生',
    huanz varchar(255) comment '患者',
    jiany varchar(255) comment '建议',
    xiangq varchar(2000) comment '建议详情',
    createtime datetime comment '建议时间',
    PRIMARY KEY (`id`)
)comment '医生建议表';
create table tb_phq (
    id varchar(255) comment '主键',
    createtime datetime comment '测试时间',
    cesr varchar(255) comment '测试人',
    s1 varchar(255) comment '做事提不起劲没兴趣',
    s2 varchar(255) comment '感到心情低落沮丧',
    s3 varchar(255) comment '入睡难睡不安稳',
    s4 varchar(255) comment '感觉疲倦没活力',
    s5 varchar(255) comment '食欲不振或吃太多',
    s6 varchar(255) comment '觉得自己很糟',
    s7 varchar(255) comment '对事物专注有困难',
    s8 varchar(255) comment '动作或说话速度缓',
    s9 varchar(255) comment '有死或伤害自己的念头',
    score int comment '总分',
    jieg varchar(255) comment '结果',
    PRIMARY KEY (`id`)
)comment 'PHQ量表表';
create table tb_madrs (
    id varchar(255) comment '主键',
    createtime datetime comment '测试时间',
    cesr varchar(255) comment '测试人',
    s1 varchar(255) comment '观察到的抑郁',
    s2 varchar(255) comment '抑郁主诉',
    s3 varchar(255) comment '内心紧张',
    s4 varchar(255) comment '睡眠减少',
    s5 varchar(255) comment '食欲减退',
    s6 varchar(255) comment '注意集中困难',
    s7 varchar(255) comment '懒散',
    s8 varchar(255) comment '感受不能',
    s9 varchar(255) comment '悲观思想',
    s10 varchar(255) comment '自杀观念',
    score int comment '总分',
    jieg varchar(255) comment '结果',
    PRIMARY KEY (`id`)
)comment 'MADRS量表表';
CREATE TABLE tb_cesd (
    id varchar(255) comment '主键',
    createtime datetime comment '测试时间',
    cesr varchar(255) comment '测试人',
    s1 varchar(255) comment '题目1',
    s2 varchar(255) comment '题目2',
    s3 varchar(255) comment '题目3',
    s4 varchar(255) comment '题目4',
    s5 varchar(255) comment '题目5',
    s6 varchar(255) comment '题目6',
    s7 varchar(255) comment '题目7',
    s8 varchar(255) comment '题目8',
    s9 varchar(255) comment '题目9',
    s10 varchar(255) comment '题目10',
    s11 varchar(255) comment '题目11',
    s12 varchar(255) comment '题目12',
    s13 varchar(255) comment '题目13',
    s14 varchar(255) comment '题目14',
    s15 varchar(255) comment '题目15',
    s16 varchar(255) comment '题目16',
    s17 varchar(255) comment '题目17',
    s18 varchar(255) comment '题目18',
    s19 varchar(255) comment '题目19',
    s20 varchar(255) comment '题目20',
    score int comment '总分',
    jieg varchar(255) comment '结果',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='CES-D量表表';

create table tb_article (
    id varchar(255) comment '主键',
    title varchar(255) comment '标题',
    content_md mediumtext comment '文章markdown内容',
    summary varchar(500) comment '摘要',
    cover varchar(255) comment '封面图URL',
    tags varchar(255) comment '标签，逗号分隔',
    status varchar(20) comment '状态:ONLINE/OFFLINE',
    author varchar(255) comment '作者',
    createtime datetime comment '创建时间',
    updatetime datetime comment '更新时间',
    PRIMARY KEY (`id`)
) comment '心理健康知识文章表';
create table tb_fmri (
    id varchar(255) comment '主键',
    huanz varchar(255) comment '患者ID',
    image varchar(255) comment '上传图片fileid',
    status varchar(20) comment '状态:PENDING/RUNNING/SUCCESS/FAILED',
    result_label varchar(255) comment '识别结论/分类标签',
    result_score varchar(64) comment '置信度/分数',
    result_json text comment '模型原始返回JSON',
    remark varchar(500) comment '备注',
    createtime datetime comment '创建时间',
    finishtime datetime comment '完成时间',
    PRIMARY KEY (`id`)
) comment 'fMRI识别记录表';
CREATE TABLE `tb_chat` (
  `id`         varchar(64)  NOT NULL COMMENT '主键',
  `sid`        varchar(64)  NOT NULL COMMENT '发送者ID',
  `rid`        varchar(64)  NOT NULL COMMENT '接收者ID（单房间模式用 service-room）',
  `stype`      varchar(32)  NOT NULL COMMENT '发送者类型（doctor/patient/admin 等）',
  `rtype`      varchar(32)  NOT NULL COMMENT '接收者类型（单房间模式用 room）',
  `content`    text         NOT NULL COMMENT '消息内容',
  `createtime` datetime     NOT NULL COMMENT '创建时间',
  `flag`       char(1)      NOT NULL DEFAULT 'N' COMMENT '是否已读 N/Y',
  PRIMARY KEY (`id`),
  KEY `idx_rid_time` (`rid`,`createtime`),
  KEY `idx_rid_flag` (`rid`,`flag`),
  KEY `idx_pair` (`sid`,`rid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='聊天消息';



-- TODO 创建 随机数据
    
-- 管理员 插入语句
insert into tb_admin values('90','mmm','123','李心水','17091664003');
insert into tb_admin values('91','ccm','123','李阳舒','17990659941');
insert into tb_admin values('92','andy','123','李昆颉','17791664503');
insert into tb_admin values('93','fff','123','洪建同','15758888743');
insert into tb_admin values('94','neja','123','王嘉牛','17650654541');

    
-- 医生 插入语句
insert into tb_doctor values('95','oo','123','张光熙','男','17091664003','427328','29');
insert into tb_doctor values('96','hhh','123','李宇文','女','17751660503','167554','13');
insert into tb_doctor values('97','sss','123','王嘉下','男','17051660503','836878','17');
insert into tb_doctor values('98','meik','123','钟停停','男','18781660743','304314','19');
insert into tb_doctor values('99','ccc','123','胡哲茂','女','17693364501','491003','20');
INSERT INTO tb_doctor VALUES ('105', '1', '1', '何杰', '男', '13850049065', '491007','20');


    
-- 患者 插入语句
insert into tb_patient values('100','csuq','123','洪金宝','男','15758840453','130102200203250452','轻度');
insert into tb_patient values('101','bbl','123','张烨磊','女','17091664003','511502200112223189','中度');
insert into tb_patient values('102','ddn','123','王尼玛','男','13359540563','654022200201228282','中度');
insert into tb_patient values('103','dymi','123','张西磊','女','17650654541','350105200206138481','中度');
insert into tb_patient values('104','ndga','123','叶宏邈','男','13850049063','210203200203100011','中度');
INSERT INTO tb_patient VALUES ('105', '1', '1', '何杰', '男', '13850049065', '210203200203100011','中度');

    
    
-- PHQ量表 插入语句
insert into tb_phq values('110','2024-12-15 17:31:21','103','0没有','1有几天','1有几天','1有几天','3几乎每天','0没有','3几乎每天','1有几天','3几乎每天','61','结果64');
insert into tb_phq values('111','2024-12-15 17:31:21','100','1有几天','0没有','1有几天','3几乎每天','1有几天','3几乎每天','3几乎每天','3几乎每天','0没有','49','结果36');
insert into tb_phq values('112','2024-12-15 17:31:21','102','3几乎每天','2一半以上时间','0没有','0没有','0没有','2一半以上时间','1有几天','2一半以上时间','1有几天','77','结果43');
insert into tb_phq values('113','2024-12-15 17:31:21','102','0没有','0没有','3几乎每天','2一半以上时间','2一半以上时间','3几乎每天','0没有','1有几天','2一半以上时间','44','结果54');
insert into tb_phq values('114','2024-12-15 17:31:21','100','0没有','2一半以上时间','0没有','2一半以上时间','0没有','2一半以上时间','3几乎每天','1有几天','0没有','31','结果34');

    
-- MADRS量表 插入语句
insert into tb_madrs values('115','2024-12-15 17:31:21','100','6整天抑郁极度严重','0在日常心境中偶有抑郁','2偶有紧张不安及难以言明的不舒服感','6每天睡眠总时间不超过2－3小时','4没有食欲食而无味','2','0活动发动并无困难动作不慢','6呈情感麻木状态不能体验愤怒、悲痛和愉快对亲友全无感情。','0无','0无','10','');
insert into tb_madrs values('116','2024-12-15 17:31:21','104','6整天抑郁极度严重','2有抑郁或情绪低沉但可使之愉快些','0平静偶有瞬间的紧张','6每天睡眠总时间不超过2－3小时','6不愿进食需他人帮助。','2','6完全呈懒散状态无人帮助什么也干不了','2对日常趣事的享受减退','4持久的自责或肯定的但尚近情理的自罪对前途悲观','0无','30','');
insert into tb_madrs values('117','2024-12-15 17:31:21','100','2看起来是悲伤的但能使之高兴一些','0在日常心境中偶有抑郁','2偶有紧张不安及难以言明的不舒服感','4睡眠减少或睡眠中断2小时以上','4没有食欲食而无味','6','6完全呈懒散状态无人帮助什么也干不了','6呈情感麻木状态不能体验愤怒、悲痛和愉快对亲友全无感情。','4持久的自责或肯定的但尚近情理的自罪对前途悲观','4感到不如死了的好常有自杀念头认为自杀是一种可能的自我解决的方法但尚无切实的自杀计划','25','');
insert into tb_madrs values('118','2024-12-15 17:31:21','104','0无','0在日常心境中偶有抑郁','4持久的内心紧张或间歇呈现的恐惧状态要花费相当努力方能克制','6每天睡眠总时间不超过2－3小时','6不愿进食需他人帮助。','偶有思想集中困难','6完全呈懒散状态无人帮助什么也干不了','4对周围不感兴趣对朋友和熟人缺乏感情','6自我毁灭、自我悔恨或感罪恶深重的妄想荒谬绝伦、难以动摇的自我谴责 。','2对生活厌倦偶有瞬间即逝的自杀念头','20','');
insert into tb_madrs values('119','2024-12-15 17:31:21','101','2看起来是悲伤的但能使之高兴一些','0在日常心境中偶有抑郁','6持续的恐惧和苦恼极度惊恐','0睡眠如常','4没有食欲食而无味','2','4即使简单的日常活动也难以发动需花很大努力','6呈情感麻木状态不能体验愤怒、悲痛和愉快对亲友全无感情。','0无','4感到不如死了的好常有自杀念头认为自杀是一种可能的自我解决的方法但尚无切实的自杀计划','20','');


-- TODO3 创建用户并授权
DROP USER IF EXISTS 'docter_manage'@'%';
CREATE USER 'docter_manage'@'%' IDENTIFIED BY 'docter_manage';
GRANT ALL ON docter_manage.* TO 'docter_manage'@'%';

