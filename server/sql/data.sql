
--
-- Dumping data for table `sys_role`
--

INSERT INTO `sys_role` VALUES (1,'超级管理员','admin',1,'1',1,1,'0','0','admin','2025-07-18 02:26:18','',NULL,'超级管理员');
INSERT INTO `sys_role` VALUES (2,'普通角色','common',2,'2',1,1,'0','0','admin','2025-07-18 02:26:18','admin','2025-07-19 16:06:25','普通角色');
INSERT INTO `sys_role` VALUES (100,'文档管理员','article_admin',1,'1',0,0,'0','0','admin','2025-07-19 16:09:49','admin','2025-07-26 16:30:57',NULL);

--
-- Dumping data for table `sys_menu`
--

LOCK TABLES `sys_menu` WRITE;
/*!40000 ALTER TABLE `sys_menu` DISABLE KEYS */;
INSERT INTO `sys_menu` VALUES (1,'系统管理',0,2,'system',NULL,'','',1,0,'M','0','0','','system','admin','2025-07-18 02:26:19','admin','2025-07-19 15:22:42','系统管理目录');
INSERT INTO `sys_menu` VALUES (2,'系统监控',0,3,'monitor',NULL,'','',1,0,'M','0','0','','monitor','admin','2025-07-18 02:26:19','admin','2025-07-19 15:22:57','系统监控目录');
INSERT INTO `sys_menu` VALUES (3,'系统工具',0,10,'tool',NULL,'','',1,0,'M','0','1','','tool','admin','2025-07-18 02:26:19','admin','2025-07-19 15:23:03','系统工具目录');
INSERT INTO `sys_menu` VALUES (100,'用户管理',1,1,'user','system/user/index','','',1,0,'C','0','0','system:user:list','user','admin','2025-07-18 02:26:20','',NULL,'用户管理菜单');
INSERT INTO `sys_menu` VALUES (101,'角色管理',1,2,'role','system/role/index','','',1,0,'C','0','0','system:role:list','peoples','admin','2025-07-18 02:26:20','',NULL,'角色管理菜单');
INSERT INTO `sys_menu` VALUES (102,'菜单管理',1,3,'menu','system/menu/index','','',1,0,'C','0','0','system:menu:list','tree-table','admin','2025-07-18 02:26:20','',NULL,'菜单管理菜单');
INSERT INTO `sys_menu` VALUES (103,'部门管理',1,4,'dept','system/dept/index','','',1,0,'C','0','0','system:dept:list','tree','admin','2025-07-18 02:26:20','',NULL,'部门管理菜单');
INSERT INTO `sys_menu` VALUES (104,'岗位管理',1,5,'post','system/post/index','','',1,0,'C','0','0','system:post:list','post','admin','2025-07-18 02:26:20','',NULL,'岗位管理菜单');
INSERT INTO `sys_menu` VALUES (105,'字典管理',1,6,'dict','system/dict/index','','',1,0,'C','0','0','system:dict:list','dict','admin','2025-07-18 02:26:21','',NULL,'字典管理菜单');
INSERT INTO `sys_menu` VALUES (106,'参数设置',1,7,'config','system/config/index','','',1,0,'C','0','0','system:config:list','edit','admin','2025-07-18 02:26:21','',NULL,'参数设置菜单');
INSERT INTO `sys_menu` VALUES (107,'通知公告',1,8,'notice','system/notice/index','','',1,0,'C','0','0','system:notice:list','message','admin','2025-07-18 02:26:21','',NULL,'通知公告菜单');
INSERT INTO `sys_menu` VALUES (108,'日志管理',1,9,'log','','','',1,0,'M','0','0','','log','admin','2025-07-18 02:26:21','',NULL,'日志管理菜单');
INSERT INTO `sys_menu` VALUES (109,'在线用户',2,1,'online','monitor/online/index','','',1,0,'C','0','0','monitor:online:list','online','admin','2025-07-18 02:26:22','',NULL,'在线用户菜单');
INSERT INTO `sys_menu` VALUES (110,'定时任务',2,2,'job','monitor/job/index','','',1,0,'C','0','0','monitor:job:list','job','admin','2025-07-18 02:26:22','',NULL,'定时任务菜单');
INSERT INTO `sys_menu` VALUES (111,'数据监控',2,3,'druid','monitor/druid/index','','',1,0,'C','0','0','monitor:druid:list','druid','admin','2025-07-18 02:26:22','',NULL,'数据监控菜单');
INSERT INTO `sys_menu` VALUES (112,'服务监控',2,4,'server','monitor/server/index','','',1,0,'C','0','0','monitor:server:list','server','admin','2025-07-18 02:26:22','',NULL,'服务监控菜单');
INSERT INTO `sys_menu` VALUES (113,'缓存监控',2,5,'cache','monitor/cache/index','','',1,0,'C','0','0','monitor:cache:list','redis','admin','2025-07-18 02:26:22','',NULL,'缓存监控菜单');
INSERT INTO `sys_menu` VALUES (114,'缓存列表',2,6,'cacheList','monitor/cache/list','','',1,0,'C','0','0','monitor:cache:list','redis-list','admin','2025-07-18 02:26:22','',NULL,'缓存列表菜单');
INSERT INTO `sys_menu` VALUES (115,'表单构建',3,1,'build','tool/build/index','','',1,0,'C','0','0','tool:build:list','build','admin','2025-07-18 02:26:23','',NULL,'表单构建菜单');
INSERT INTO `sys_menu` VALUES (116,'代码生成',3,2,'gen','tool/gen/index','','',1,0,'C','0','0','tool:gen:list','code','admin','2025-07-18 02:26:23','',NULL,'代码生成菜单');
INSERT INTO `sys_menu` VALUES (117,'系统接口',3,3,'swagger','tool/swagger/index','','',1,0,'C','0','0','tool:swagger:list','swagger','admin','2025-07-18 02:26:23','',NULL,'系统接口菜单');
INSERT INTO `sys_menu` VALUES (500,'操作日志',108,1,'operlog','monitor/operlog/index','','',1,0,'C','0','0','monitor:operlog:list','form','admin','2025-07-18 02:26:23','',NULL,'操作日志菜单');
INSERT INTO `sys_menu` VALUES (501,'登录日志',108,2,'logininfor','monitor/logininfor/index','','',1,0,'C','0','0','monitor:logininfor:list','logininfor','admin','2025-07-18 02:26:24','',NULL,'登录日志菜单');
INSERT INTO `sys_menu` VALUES (1000,'用户查询',100,1,'','','','',1,0,'F','0','0','system:user:query','#','admin','2025-07-18 02:26:24','',NULL,'');
INSERT INTO `sys_menu` VALUES (1001,'用户新增',100,2,'','','','',1,0,'F','0','0','system:user:add','#','admin','2025-07-18 02:26:24','',NULL,'');
INSERT INTO `sys_menu` VALUES (1002,'用户修改',100,3,'','','','',1,0,'F','0','0','system:user:edit','#','admin','2025-07-18 02:26:24','',NULL,'');
INSERT INTO `sys_menu` VALUES (1003,'用户删除',100,4,'','','','',1,0,'F','0','0','system:user:remove','#','admin','2025-07-18 02:26:24','',NULL,'');
INSERT INTO `sys_menu` VALUES (1004,'用户导出',100,5,'','','','',1,0,'F','0','0','system:user:export','#','admin','2025-07-18 02:26:25','',NULL,'');
INSERT INTO `sys_menu` VALUES (1005,'用户导入',100,6,'','','','',1,0,'F','0','0','system:user:import','#','admin','2025-07-18 02:26:25','',NULL,'');
INSERT INTO `sys_menu` VALUES (1006,'重置密码',100,7,'','','','',1,0,'F','0','0','system:user:resetPwd','#','admin','2025-07-18 02:26:25','',NULL,'');
INSERT INTO `sys_menu` VALUES (1007,'角色查询',101,1,'','','','',1,0,'F','0','0','system:role:query','#','admin','2025-07-18 02:26:25','',NULL,'');
INSERT INTO `sys_menu` VALUES (1008,'角色新增',101,2,'','','','',1,0,'F','0','0','system:role:add','#','admin','2025-07-18 02:26:25','',NULL,'');
INSERT INTO `sys_menu` VALUES (1009,'角色修改',101,3,'','','','',1,0,'F','0','0','system:role:edit','#','admin','2025-07-18 02:26:26','',NULL,'');
INSERT INTO `sys_menu` VALUES (1010,'角色删除',101,4,'','','','',1,0,'F','0','0','system:role:remove','#','admin','2025-07-18 02:26:26','',NULL,'');
INSERT INTO `sys_menu` VALUES (1011,'角色导出',101,5,'','','','',1,0,'F','0','0','system:role:export','#','admin','2025-07-18 02:26:26','',NULL,'');
INSERT INTO `sys_menu` VALUES (1012,'菜单查询',102,1,'','','','',1,0,'F','0','0','system:menu:query','#','admin','2025-07-18 02:26:26','',NULL,'');
INSERT INTO `sys_menu` VALUES (1013,'菜单新增',102,2,'','','','',1,0,'F','0','0','system:menu:add','#','admin','2025-07-18 02:26:26','',NULL,'');
INSERT INTO `sys_menu` VALUES (1014,'菜单修改',102,3,'','','','',1,0,'F','0','0','system:menu:edit','#','admin','2025-07-18 02:26:27','',NULL,'');
INSERT INTO `sys_menu` VALUES (1015,'菜单删除',102,4,'','','','',1,0,'F','0','0','system:menu:remove','#','admin','2025-07-18 02:26:27','',NULL,'');
INSERT INTO `sys_menu` VALUES (1016,'部门查询',103,1,'','','','',1,0,'F','0','0','system:dept:query','#','admin','2025-07-18 02:26:27','',NULL,'');
INSERT INTO `sys_menu` VALUES (1017,'部门新增',103,2,'','','','',1,0,'F','0','0','system:dept:add','#','admin','2025-07-18 02:26:27','',NULL,'');
INSERT INTO `sys_menu` VALUES (1018,'部门修改',103,3,'','','','',1,0,'F','0','0','system:dept:edit','#','admin','2025-07-18 02:26:27','',NULL,'');
INSERT INTO `sys_menu` VALUES (1019,'部门删除',103,4,'','','','',1,0,'F','0','0','system:dept:remove','#','admin','2025-07-18 02:26:28','',NULL,'');
INSERT INTO `sys_menu` VALUES (1020,'岗位查询',104,1,'','','','',1,0,'F','0','0','system:post:query','#','admin','2025-07-18 02:26:28','',NULL,'');
INSERT INTO `sys_menu` VALUES (1021,'岗位新增',104,2,'','','','',1,0,'F','0','0','system:post:add','#','admin','2025-07-18 02:26:28','',NULL,'');
INSERT INTO `sys_menu` VALUES (1022,'岗位修改',104,3,'','','','',1,0,'F','0','0','system:post:edit','#','admin','2025-07-18 02:26:28','',NULL,'');
INSERT INTO `sys_menu` VALUES (1023,'岗位删除',104,4,'','','','',1,0,'F','0','0','system:post:remove','#','admin','2025-07-18 02:26:28','',NULL,'');
INSERT INTO `sys_menu` VALUES (1024,'岗位导出',104,5,'','','','',1,0,'F','0','0','system:post:export','#','admin','2025-07-18 02:26:29','',NULL,'');
INSERT INTO `sys_menu` VALUES (1025,'字典查询',105,1,'#','','','',1,0,'F','0','0','system:dict:query','#','admin','2025-07-18 02:26:29','',NULL,'');
INSERT INTO `sys_menu` VALUES (1026,'字典新增',105,2,'#','','','',1,0,'F','0','0','system:dict:add','#','admin','2025-07-18 02:26:29','',NULL,'');
INSERT INTO `sys_menu` VALUES (1027,'字典修改',105,3,'#','','','',1,0,'F','0','0','system:dict:edit','#','admin','2025-07-18 02:26:29','',NULL,'');
INSERT INTO `sys_menu` VALUES (1028,'字典删除',105,4,'#','','','',1,0,'F','0','0','system:dict:remove','#','admin','2025-07-18 02:26:30','',NULL,'');
INSERT INTO `sys_menu` VALUES (1029,'字典导出',105,5,'#','','','',1,0,'F','0','0','system:dict:export','#','admin','2025-07-18 02:26:30','',NULL,'');
INSERT INTO `sys_menu` VALUES (1030,'参数查询',106,1,'#','','','',1,0,'F','0','0','system:config:query','#','admin','2025-07-18 02:26:30','',NULL,'');
INSERT INTO `sys_menu` VALUES (1031,'参数新增',106,2,'#','','','',1,0,'F','0','0','system:config:add','#','admin','2025-07-18 02:26:30','',NULL,'');
INSERT INTO `sys_menu` VALUES (1032,'参数修改',106,3,'#','','','',1,0,'F','0','0','system:config:edit','#','admin','2025-07-18 02:26:30','',NULL,'');
INSERT INTO `sys_menu` VALUES (1033,'参数删除',106,4,'#','','','',1,0,'F','0','0','system:config:remove','#','admin','2025-07-18 02:26:31','',NULL,'');
INSERT INTO `sys_menu` VALUES (1034,'参数导出',106,5,'#','','','',1,0,'F','0','0','system:config:export','#','admin','2025-07-18 02:26:31','',NULL,'');
INSERT INTO `sys_menu` VALUES (1035,'公告查询',107,1,'#','','','',1,0,'F','0','0','system:notice:query','#','admin','2025-07-18 02:26:31','',NULL,'');
INSERT INTO `sys_menu` VALUES (1036,'公告新增',107,2,'#','','','',1,0,'F','0','0','system:notice:add','#','admin','2025-07-18 02:26:31','',NULL,'');
INSERT INTO `sys_menu` VALUES (1037,'公告修改',107,3,'#','','','',1,0,'F','0','0','system:notice:edit','#','admin','2025-07-18 02:26:31','',NULL,'');
INSERT INTO `sys_menu` VALUES (1038,'公告删除',107,4,'#','','','',1,0,'F','0','0','system:notice:remove','#','admin','2025-07-18 02:26:32','',NULL,'');
INSERT INTO `sys_menu` VALUES (1039,'操作查询',500,1,'#','','','',1,0,'F','0','0','monitor:operlog:query','#','admin','2025-07-18 02:26:32','',NULL,'');
INSERT INTO `sys_menu` VALUES (1040,'操作删除',500,2,'#','','','',1,0,'F','0','0','monitor:operlog:remove','#','admin','2025-07-18 02:26:33','',NULL,'');
INSERT INTO `sys_menu` VALUES (1041,'日志导出',500,3,'#','','','',1,0,'F','0','0','monitor:operlog:export','#','admin','2025-07-18 02:26:33','',NULL,'');
INSERT INTO `sys_menu` VALUES (1042,'登录查询',501,1,'#','','','',1,0,'F','0','0','monitor:logininfor:query','#','admin','2025-07-18 02:26:33','',NULL,'');
INSERT INTO `sys_menu` VALUES (1043,'登录删除',501,2,'#','','','',1,0,'F','0','0','monitor:logininfor:remove','#','admin','2025-07-18 02:26:33','',NULL,'');
INSERT INTO `sys_menu` VALUES (1044,'日志导出',501,3,'#','','','',1,0,'F','0','0','monitor:logininfor:export','#','admin','2025-07-18 02:26:34','',NULL,'');
INSERT INTO `sys_menu` VALUES (1045,'账户解锁',501,4,'#','','','',1,0,'F','0','0','monitor:logininfor:unlock','#','admin','2025-07-18 02:26:34','',NULL,'');
INSERT INTO `sys_menu` VALUES (1046,'在线查询',109,1,'#','','','',1,0,'F','0','0','monitor:online:query','#','admin','2025-07-18 02:26:34','',NULL,'');
INSERT INTO `sys_menu` VALUES (1047,'批量强退',109,2,'#','','','',1,0,'F','0','0','monitor:online:batchLogout','#','admin','2025-07-18 02:26:34','',NULL,'');
INSERT INTO `sys_menu` VALUES (1048,'单条强退',109,3,'#','','','',1,0,'F','0','0','monitor:online:forceLogout','#','admin','2025-07-18 02:26:34','',NULL,'');
INSERT INTO `sys_menu` VALUES (1049,'任务查询',110,1,'#','','','',1,0,'F','0','0','monitor:job:query','#','admin','2025-07-18 02:26:35','',NULL,'');
INSERT INTO `sys_menu` VALUES (1050,'任务新增',110,2,'#','','','',1,0,'F','0','0','monitor:job:add','#','admin','2025-07-18 02:26:35','',NULL,'');
INSERT INTO `sys_menu` VALUES (1051,'任务修改',110,3,'#','','','',1,0,'F','0','0','monitor:job:edit','#','admin','2025-07-18 02:26:35','',NULL,'');
INSERT INTO `sys_menu` VALUES (1052,'任务删除',110,4,'#','','','',1,0,'F','0','0','monitor:job:remove','#','admin','2025-07-18 02:26:36','',NULL,'');
INSERT INTO `sys_menu` VALUES (1053,'状态修改',110,5,'#','','','',1,0,'F','0','0','monitor:job:changeStatus','#','admin','2025-07-18 02:26:36','',NULL,'');
INSERT INTO `sys_menu` VALUES (1054,'任务导出',110,6,'#','','','',1,0,'F','0','0','monitor:job:export','#','admin','2025-07-18 02:26:36','',NULL,'');
INSERT INTO `sys_menu` VALUES (1055,'生成查询',116,1,'#','','','',1,0,'F','0','0','tool:gen:query','#','admin','2025-07-18 02:26:36','',NULL,'');
INSERT INTO `sys_menu` VALUES (1056,'生成修改',116,2,'#','','','',1,0,'F','0','0','tool:gen:edit','#','admin','2025-07-18 02:26:36','',NULL,'');
INSERT INTO `sys_menu` VALUES (1057,'生成删除',116,3,'#','','','',1,0,'F','0','0','tool:gen:remove','#','admin','2025-07-18 02:26:37','',NULL,'');
INSERT INTO `sys_menu` VALUES (1058,'导入代码',116,4,'#','','','',1,0,'F','0','0','tool:gen:import','#','admin','2025-07-18 02:26:37','',NULL,'');
INSERT INTO `sys_menu` VALUES (1059,'预览代码',116,5,'#','','','',1,0,'F','0','0','tool:gen:preview','#','admin','2025-07-18 02:26:37','',NULL,'');
INSERT INTO `sys_menu` VALUES (1060,'生成代码',116,6,'#','','','',1,0,'F','0','0','tool:gen:code','#','admin','2025-07-18 02:26:37','',NULL,'');
INSERT INTO `sys_menu` VALUES (2000,'文档管理',0,1,'/articles',NULL,NULL,'',1,0,'M','0','0',NULL,'documentation','admin','2025-07-19 15:08:12','',NULL,'');
INSERT INTO `sys_menu` VALUES (2003,'文章管理',2000,2,'document','articles/document',NULL,'',1,1,'C','0','0','articles:document:list','education','admin','2025-07-19 15:11:07','admin','2025-07-21 06:48:10','');
INSERT INTO `sys_menu` VALUES (2004,'编辑器',2000,3,'editor','articles/editor',NULL,'',1,0,'C','0','0','','edit','admin','2025-07-19 15:11:50','admin','2025-08-16 07:28:10','');

INSERT INTO `sys_dept` VALUES (100,0,'0','MD CMS',0,'mdcms','15888888888','','0','0','admin','2025-07-18 02:26:13','admin','2025-07-26 16:31:42');
INSERT INTO `sys_dept` VALUES (101,100,'0,100','技术部',1,'mdcms','15888888888','ry@qq.com','0','0','admin','2025-07-18 02:26:13','admin','2025-07-18 03:41:43');
INSERT INTO `sys_dept` VALUES (102,100,'0,100','长沙分公司',2,'若依','15888888888','ry@qq.com','0','2','admin','2025-07-18 02:26:14','',NULL);
INSERT INTO `sys_dept` VALUES (103,101,'0,100,101','研发部',1,'mdcms','15888888888','ry@qq.com','0','0','admin','2025-07-18 02:26:14','admin','2025-07-18 03:44:01');
INSERT INTO `sys_dept` VALUES (104,101,'0,100,101','市场部门',2,'若依','15888888888','ry@qq.com','0','2','admin','2025-07-18 02:26:14','',NULL);
INSERT INTO `sys_dept` VALUES (105,101,'0,100,101','测试部门',3,'若依','15888888888','ry@qq.com','0','2','admin','2025-07-18 02:26:14','',NULL);
INSERT INTO `sys_dept` VALUES (106,101,'0,100,101','财务部门',4,'若依','15888888888','ry@qq.com','0','2','admin','2025-07-18 02:26:14','',NULL);
INSERT INTO `sys_dept` VALUES (107,101,'0,100,101','运维部门',5,'若依','15888888888','ry@qq.com','0','2','admin','2025-07-18 02:26:14','',NULL);
INSERT INTO `sys_dept` VALUES (108,102,'0,100,102','市场部门',1,'若依','15888888888','ry@qq.com','0','2','admin','2025-07-18 02:26:15','',NULL);
INSERT INTO `sys_dept` VALUES (109,102,'0,100,102','财务部门',2,'若依','15888888888','ry@qq.com','0','2','admin','2025-07-18 02:26:15','',NULL);
INSERT INTO `sys_dept` VALUES (200,100,'0,100','运营部',0,NULL,NULL,NULL,'0','0','admin','2025-07-19 15:16:37','',NULL);


--
-- Dumping data for table `sys_dict_data`
--

LOCK TABLES `sys_dict_data` WRITE;
/*!40000 ALTER TABLE `sys_dict_data` DISABLE KEYS */;
INSERT INTO `sys_dict_data` VALUES (1,1,'男','0','sys_user_sex','','','Y','0','admin','2025-07-18 02:27:02','',NULL,'性别男');
INSERT INTO `sys_dict_data` VALUES (2,2,'女','1','sys_user_sex','','','N','0','admin','2025-07-18 02:27:02','',NULL,'性别女');
INSERT INTO `sys_dict_data` VALUES (3,3,'未知','2','sys_user_sex','','','N','0','admin','2025-07-18 02:27:02','',NULL,'性别未知');
INSERT INTO `sys_dict_data` VALUES (4,1,'显示','0','sys_show_hide','','primary','Y','0','admin','2025-07-18 02:27:03','',NULL,'显示菜单');
INSERT INTO `sys_dict_data` VALUES (5,2,'隐藏','1','sys_show_hide','','danger','N','0','admin','2025-07-18 02:27:03','',NULL,'隐藏菜单');
INSERT INTO `sys_dict_data` VALUES (6,1,'正常','0','sys_normal_disable','','primary','Y','0','admin','2025-07-18 02:27:03','',NULL,'正常状态');
INSERT INTO `sys_dict_data` VALUES (7,2,'停用','1','sys_normal_disable','','danger','N','0','admin','2025-07-18 02:27:04','',NULL,'停用状态');
INSERT INTO `sys_dict_data` VALUES (8,1,'正常','0','sys_job_status','','primary','Y','0','admin','2025-07-18 02:27:04','',NULL,'正常状态');
INSERT INTO `sys_dict_data` VALUES (9,2,'暂停','1','sys_job_status','','danger','N','0','admin','2025-07-18 02:27:04','',NULL,'停用状态');
INSERT INTO `sys_dict_data` VALUES (10,1,'默认','DEFAULT','sys_job_group','','','Y','0','admin','2025-07-18 02:27:04','',NULL,'默认分组');
INSERT INTO `sys_dict_data` VALUES (11,2,'系统','SYSTEM','sys_job_group','','','N','0','admin','2025-07-18 02:27:05','',NULL,'系统分组');
INSERT INTO `sys_dict_data` VALUES (12,1,'是','Y','sys_yes_no','','primary','Y','0','admin','2025-07-18 02:27:05','',NULL,'系统默认是');
INSERT INTO `sys_dict_data` VALUES (13,2,'否','N','sys_yes_no','','danger','N','0','admin','2025-07-18 02:27:05','',NULL,'系统默认否');
INSERT INTO `sys_dict_data` VALUES (14,1,'通知','1','sys_notice_type','','warning','Y','0','admin','2025-07-18 02:27:05','',NULL,'通知');
INSERT INTO `sys_dict_data` VALUES (15,2,'公告','2','sys_notice_type','','success','N','0','admin','2025-07-18 02:27:05','',NULL,'公告');
INSERT INTO `sys_dict_data` VALUES (16,1,'正常','0','sys_notice_status','','primary','Y','0','admin','2025-07-18 02:27:06','',NULL,'正常状态');
INSERT INTO `sys_dict_data` VALUES (17,2,'关闭','1','sys_notice_status','','danger','N','0','admin','2025-07-18 02:27:06','',NULL,'关闭状态');
INSERT INTO `sys_dict_data` VALUES (18,99,'其他','0','sys_oper_type','','info','N','0','admin','2025-07-18 02:27:06','',NULL,'其他操作');
INSERT INTO `sys_dict_data` VALUES (19,1,'新增','1','sys_oper_type','','info','N','0','admin','2025-07-18 02:27:06','',NULL,'新增操作');
INSERT INTO `sys_dict_data` VALUES (20,2,'修改','2','sys_oper_type','','info','N','0','admin','2025-07-18 02:27:06','',NULL,'修改操作');
INSERT INTO `sys_dict_data` VALUES (21,3,'删除','3','sys_oper_type','','danger','N','0','admin','2025-07-18 02:27:06','',NULL,'删除操作');
INSERT INTO `sys_dict_data` VALUES (22,4,'授权','4','sys_oper_type','','primary','N','0','admin','2025-07-18 02:27:07','',NULL,'授权操作');
INSERT INTO `sys_dict_data` VALUES (23,5,'导出','5','sys_oper_type','','warning','N','0','admin','2025-07-18 02:27:07','',NULL,'导出操作');
INSERT INTO `sys_dict_data` VALUES (24,6,'导入','6','sys_oper_type','','warning','N','0','admin','2025-07-18 02:27:07','',NULL,'导入操作');
INSERT INTO `sys_dict_data` VALUES (25,7,'强退','7','sys_oper_type','','danger','N','0','admin','2025-07-18 02:27:07','',NULL,'强退操作');
INSERT INTO `sys_dict_data` VALUES (26,8,'生成代码','8','sys_oper_type','','warning','N','0','admin','2025-07-18 02:27:08','',NULL,'生成操作');
INSERT INTO `sys_dict_data` VALUES (27,9,'清空数据','9','sys_oper_type','','danger','N','0','admin','2025-07-18 02:27:08','',NULL,'清空操作');
INSERT INTO `sys_dict_data` VALUES (28,1,'成功','0','sys_common_status','','primary','N','0','admin','2025-07-18 02:27:08','',NULL,'正常状态');
INSERT INTO `sys_dict_data` VALUES (29,2,'失败','1','sys_common_status','','danger','N','0','admin','2025-07-18 02:27:08','',NULL,'停用状态');

--
-- Dumping data for table `sys_config`
--

LOCK TABLES `sys_config` WRITE;
/*!40000 ALTER TABLE `sys_config` DISABLE KEYS */;
INSERT INTO `sys_config` VALUES (1,'主框架页-默认皮肤样式名称','sys.index.skinName','skin-blue','Y','admin','2025-07-18 02:27:09','',NULL,'蓝色 skin-blue、绿色 skin-green、紫色 skin-purple、红色 skin-red、黄色 skin-yellow');
INSERT INTO `sys_config` VALUES (2,'用户管理-账号初始密码','sys.user.initPassword','123456','Y','admin','2025-07-18 02:27:09','',NULL,'初始化密码 123456');
INSERT INTO `sys_config` VALUES (3,'主框架页-侧边栏主题','sys.index.sideTheme','theme-dark','Y','admin','2025-07-18 02:27:09','',NULL,'深色主题theme-dark，浅色主题theme-light');
INSERT INTO `sys_config` VALUES (4,'账号自助-验证码开关','sys.account.captchaEnabled','true','Y','admin','2025-07-18 02:27:09','',NULL,'是否开启验证码功能（true开启，false关闭）');
INSERT INTO `sys_config` VALUES (5,'账号自助-是否开启用户注册功能','sys.account.registerUser','false','Y','admin','2025-07-18 02:27:10','',NULL,'是否开启注册用户功能（true开启，false关闭）');
INSERT INTO `sys_config` VALUES (6,'用户登录-黑名单列表','sys.login.blackIPList','','Y','admin','2025-07-18 02:27:10','',NULL,'设置登录IP黑名单限制，多个匹配项以;分隔，支持匹配（*通配、网段）');
INSERT INTO `sys_config` VALUES (7,'用户管理-初始密码修改策略','sys.account.initPasswordModify','1','Y','admin','2025-07-18 02:27:10','',NULL,'0：初始密码修改策略关闭，没有任何提示，1：提醒用户，如果未修改初始密码，则在登录时就会提醒修改密码对话框');
INSERT INTO `sys_config` VALUES (8,'用户管理-账号密码更新周期','sys.account.passwordValidateDays','0','Y','admin','2025-07-18 02:27:10','',NULL,'密码更新周期（填写数字，数据初始化值为0不限制，若修改必须为大于0小于365的正整数），如果超过这个周期登录系统时，则在登录时就会提醒修改密码对话框');
INSERT INTO `sys_config` VALUES (100,'Github图片上传配置','upload.image.github','{\"repo\":\"\",\"branch\":\"main\",\"accessToken\":\"\"}','Y','admin','2025-07-22 08:07:36','admin','2025-08-14 13:01:25','github');
INSERT INTO `sys_config` VALUES (101,'阿里云OSS','upload.image.aliOSS','{\"accessKeyId\":\"\",\"accessKeySecret\":\"\",\"bucket\":\"\",\"region\":\"\",\"useSSL\":true,\"cdnHost\":\"\",\"path\":\"\"}','Y','admin','2025-07-22 08:12:48','admin','2025-08-14 13:01:40','aliOSS');
INSERT INTO `sys_config` VALUES (102,'腾讯云COS文件上传','upload.image.txCOS','{\"secretId\":\"\",\"secretKey\":\"\",\"bucket\":\"\",\"region\":\"\",\"cdnHost\":\"\",\"path\":\"\"}','Y','admin','2025-07-22 08:14:28','admin','2025-08-14 13:01:53',NULL);
INSERT INTO `sys_config` VALUES (103,'七牛云文件上传','upload.image.qiniu','{\"accessKey\":\"\",\"secretKey\":\"\",\"bucket\":\"\",\"domain\":\"\",\"region\":\"\",\"path\":\"\"}','Y','admin','2025-07-22 08:15:22','',NULL,NULL);
INSERT INTO `sys_config` VALUES (104,'MinIO文件上传','upload.image.minio','{\"endpoint\":\"\",\"port\":\"\",\"useSSL\":true,\"bucket\":\"\",\"accessKey\":\"\",\"secretKey\":\"\"}','Y','admin','2025-07-22 08:16:54','admin','2025-08-14 13:02:19',NULL);
INSERT INTO `sys_config` VALUES (105,'Telegram 图床','upload.image.telegram','{\"token\":\"\",\"chatId\":\"\"}','Y','admin','2025-07-22 08:17:45','',NULL,NULL);
INSERT INTO `sys_config` VALUES (106,'微信公众号素材','upload.image.mp','{\"proxyOrigin\":\"\",\"appID\":\"\",\"appsecret\":\"\"}','Y','admin','2025-07-22 08:19:15','',NULL,NULL);
INSERT INTO `sys_config` VALUES (107,'Cloudflare R2','upload.image.r2','{\"accountId\":\"\",\"accessKey\":\"\",\"secretKey\":\"\",\"bucket\":\"\",\"domain\":\"\",\"path\":\"\"}','Y','admin','2025-07-22 08:20:08','',NULL,NULL);
INSERT INTO `sys_config` VALUES (108,'又拍云文件上传','upload.image.upyun','{\"bucket\":\"\",\"operator\":\"\",\"password\":\"\",\"domain\":\"\",\"path\":\"\"}','Y','admin','2025-07-22 08:21:11','admin','2025-08-14 13:03:29',NULL);
INSERT INTO `sys_config` VALUES (109,'Cloudinary','upload.image.cloudinary','{\"cloudName\":\"\",\"apiKey\":\"\",\"apiSecret\":\"\",\"uploadPreset\":\"\",\"folder\":\"\",\"domain\":\"\"}','Y','admin','2025-07-22 08:21:55','',NULL,NULL);
INSERT INTO `sys_config` VALUES (110,'自定义文件上传','upload.image.custom','\\\\n  const {file, util, okCb, errCb} = CUSTOM_ARG\\\\n  const param = new FormData()\\\\n  param.append(\'file\', file)\\\\n  util.axios.post(\'http://testjenkins.shuhaisc.ltd/upload\', param, {\\\\n    headers: { \'Content-Type\': \'multipart/form-data\' }\\\\n  }).then(res =&gt; {\\\\n    okCb(res.url)\\\\n  }).catch(err =&gt; {\\\\n    errCb(err)\\\\n  })\\\\n','Y','admin','2025-07-22 08:24:19','',NULL,NULL);

--
-- Dumping data for table `sys_role_menu`
--

INSERT INTO `sys_role_menu` VALUES (2,2000);
INSERT INTO `sys_role_menu` VALUES (2,2001);
INSERT INTO `sys_role_menu` VALUES (2,2003);
INSERT INTO `sys_role_menu` VALUES (2,2004);
INSERT INTO `sys_role_menu` VALUES (100,2000);
INSERT INTO `sys_role_menu` VALUES (100,2001);
INSERT INTO `sys_role_menu` VALUES (100,2003);
INSERT INTO `sys_role_menu` VALUES (100,2004);

--
-- Dumping data for table `sys_dict_type`
--

INSERT INTO `sys_dict_type` VALUES (1,'用户性别','sys_user_sex','0','admin','2025-07-18 02:26:59','',NULL,'用户性别列表');
INSERT INTO `sys_dict_type` VALUES (2,'菜单状态','sys_show_hide','0','admin','2025-07-18 02:26:59','',NULL,'菜单状态列表');
INSERT INTO `sys_dict_type` VALUES (3,'系统开关','sys_normal_disable','0','admin','2025-07-18 02:26:59','',NULL,'系统开关列表');
INSERT INTO `sys_dict_type` VALUES (4,'任务状态','sys_job_status','0','admin','2025-07-18 02:26:59','',NULL,'任务状态列表');
INSERT INTO `sys_dict_type` VALUES (5,'任务分组','sys_job_group','0','admin','2025-07-18 02:27:00','',NULL,'任务分组列表');
INSERT INTO `sys_dict_type` VALUES (6,'系统是否','sys_yes_no','0','admin','2025-07-18 02:27:00','',NULL,'系统是否列表');
INSERT INTO `sys_dict_type` VALUES (7,'通知类型','sys_notice_type','0','admin','2025-07-18 02:27:00','',NULL,'通知类型列表');
INSERT INTO `sys_dict_type` VALUES (8,'通知状态','sys_notice_status','0','admin','2025-07-18 02:27:01','',NULL,'通知状态列表');
INSERT INTO `sys_dict_type` VALUES (9,'操作类型','sys_oper_type','0','admin','2025-07-18 02:27:01','',NULL,'操作类型列表');
INSERT INTO `sys_dict_type` VALUES (10,'系统状态','sys_common_status','0','admin','2025-07-18 02:27:01','',NULL,'登录状态列表');

--
-- Dumping data for table `sys_post`
--
INSERT INTO `sys_post` VALUES (1,'ceo','董事长',1,'0','admin','2025-07-18 02:26:17','',NULL,'');
INSERT INTO `sys_post` VALUES (5,'operations_specialist','运营专员',1,'0','admin','2025-07-19 15:16:16','',NULL,NULL);


--
-- Dumping data for table `sys_role_dept`
--

INSERT INTO `sys_role_dept` VALUES (2,100);
INSERT INTO `sys_role_dept` VALUES (2,200);

--
-- Dumping data for table `sys_user_role`
--

INSERT INTO `sys_user_role` VALUES (1,1);
INSERT INTO `sys_user_role` VALUES (101,2);
INSERT INTO `sys_user_role` VALUES (102,100);

--
-- Dumping data for table `sys_user_post`
--

INSERT INTO `sys_user_post` VALUES (1,1);
INSERT INTO `sys_user_post` VALUES (101,5);
INSERT INTO `sys_user_post` VALUES (102,5);


--
-- Dumping data for table `sys_user`
--

INSERT INTO `sys_user` VALUES (1,103,'admin','系统管理员','00','ry@163.com','15888888888','1','','$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2','0','0','127.0.0.1','2025-08-16 15:21:52','2025-07-18 02:26:16','admin','2025-07-18 02:26:16','','2025-08-16 07:21:51','管理员');
INSERT INTO `sys_user` VALUES (102,100,'hsly','黑山老妖','00','','18088888888','0','','$2a$10$ekuU7y/MCIv3pCRoOUdGauJJRYl8y2hB9jgcUMGUqZLP.e2lvwr4W','0','0','127.0.0.1','2025-08-14 19:59:37',NULL,'admin','2025-08-04 15:14:25','','2025-08-14 11:59:37',NULL);

