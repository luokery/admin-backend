-- 初始化示例数据 (PostgreSQL)
-- 默认密码: 123456 (BCrypt加密)
-- 密码哈希: $2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi

TRUNCATE users;
-- 使用 INSERT ... ON CONFLICT DO NOTHING 避免重复插入
INSERT INTO users (username, password, email, phone, age, role, status, version, delete_id) VALUES
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'admin@example.com', '13800138000', 28, 'admin', 1, 1, 0),
('张三', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'zhangsan@example.com', '13800138001', 28, 'admin', 1, 1, 0),
('李四', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'lisi@example.com', '13800138002', 25, 'user', 1, 1, 0),
('王五', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'wangwu@example.com', '13800138003', 30, 'user', 1, 1, 0),
('赵六', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'zhaoliu@example.com', '13800138004', 22, 'user', 1, 1, 0),
('钱七', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'qianqi@example.com', '13800138005', 35, 'user', 0, 1, 0)
ON CONFLICT (username) DO NOTHING;

TRUNCATE projects;
-- 初始化项目示例数据
INSERT INTO projects (project_code, project_name, description, status, start_date, end_date, version, delete_id) VALUES
('PRJ-2024-001', '智慧城市建设项目', '打造智能化城市管理系统，包括交通监控、环境监测、公共安全等子系统', 1, '2024-01-01 00:00:00', '2024-12-31 23:59:59', 1, 0),
('PRJ-2024-002', '企业数字化转型', '帮助企业实现业务流程数字化，提升运营效率', 1, '2024-03-01 00:00:00', '2024-09-30 23:59:59', 1, 0),
('PRJ-2024-003', '电商平台升级', '对现有电商平台进行架构升级和性能优化', 2, '2024-02-01 00:00:00', '2024-06-30 23:59:59', 1, 0),
('PRJ-2024-004', '移动APP开发', '开发企业移动办公APP，支持iOS和Android平台', 0, '2024-04-01 00:00:00', '2024-08-31 23:59:59', 1, 0),
('PRJ-2024-005', '数据分析平台', '构建企业级数据分析和可视化平台', 1, '2024-05-01 00:00:00', '2024-11-30 23:59:59', 1, 0)
ON CONFLICT (project_code) DO NOTHING;


TRUNCATE tbl_resource_type;
-- 初始化资源类型表
INSERT INTO tbl_resource_type (RESOURCE_TYPE_NO, RESOURCE_TYPE_NAME, RESOURCE_TYPE_CODE, SORT, CRT_USER, CRT_TIME, LST_UPD_TIME) 
VALUES
('SY0001', '目录', 'directory', 1, 'admin', '2024-01-01 00:00:00', '2024-12-31 23:59:59'),
('SY0002', '菜单', 'menu', 2, 'admin', '2024-01-01 00:00:00', '2024-12-31 23:59:59'),
('SY0003', '按钮', 'button', 3, 'admin', '2024-01-01 00:00:00', '2024-12-31 23:59:59');


TRUNCATE tbl_resource;
-- 初始化资源表
--DELETE FROM tbl_resource WHERE RESOURCE_NO IS NOT NULL;
INSERT INTO "tbl_resource" ("resource_no", "resource_type_no", "resource_name", "resource_code", "resource_parent_no", "resource_path", "icon", "sort", "version", "delete_id", "crt_user", "crt_time", "lst_upd_time", "perms", "visible", "status") VALUES
	('SM000001', 'SY0001', '系统管理', 'SystemManage', '0', '/', 'string', 0, 1, '0', 'admin', '2026-03-28 10:00:00', '2026-03-28', 'string', 'true', 0),
	('SMR00001', 'SY0002', '资源管理', 'Resource', 'SM000001', '/api/resource', 'string', 0, 1, '0', 'admin', '2026-03-28 10:00:00', '2026-03-28', 'string', 'true', 0),
	('SMR00002', 'SY0003', '创建资源', 'ResourceCreate', 'SMR00001', '/api/resource', 'string', 0, 1, '0', 'admin', '2026-03-28 10:00:00', '2026-03-28', 'resource:create', 'true', 0),
	('SMR00003', 'SY0003', '删除资源', 'ResourceDelete', 'SMR00001', '/api/resource/{id}', 'string', 1, 1, '0', 'admin', '2026-03-28 10:00:00', '2026-03-28', 'resource:delete', 'true', 0),
	('SMR00004', 'SY0003', '更新资源', 'ResourceUpdata', 'SMR00001', '/api/resource/{id}', 'string', 2, 1, '0', 'admin', '2026-03-28 10:00:00', '2026-03-28', 'resource:updata', 'true', 0),
	('SMR00005', 'SY0003', '查询资源分页', 'ResourceQueryPage', 'SMR00001', '/api/resource/page', 'string', 3, 1, '0', 'admin', '2026-03-28 10:00:00', '2026-03-28', 'resource:query:page', 'true', 0),
	('SMR00006', 'SY0003', '查询资源详情', 'ResourceQueryDetails', 'SMR00001', '/api/resource/{id}', 'string', 4, 1, '0', 'admin', '2026-03-28 10:00:00', '2026-03-28', 'resource:query:details', 'true', 0),
	('SMRT0001', 'SY0002', '资源类型管理', 'ResourceType', 'SM000001', '/api/resourcetype', 'string', 0, 1, '0', 'admin', '2026-03-28 10:00:00', '2026-03-28', 'string', 'true', 0),
	('SMRT0002', 'SY0003', '创建资源类型', 'ResourceTypeCreate', 'SMRT0001', '/api/resourcetype', 'string', 0, 1, '0', 'admin', '2026-03-28 10:00:00', '2026-03-28', 'resource:type:create', 'true', 0),
	('SMRT0003', 'SY0003', '删除资源类型', 'ResourceTypeDelete', 'SMRT0001', '/api/resourcetype/{id}', 'string', 1, 1, '0', 'admin', '2026-03-28 10:00:00', '2026-03-28', 'resource:type:delete', 'true', 0),
	('SMRT0004', 'SY0003', '更新资源类型', 'ResourceTypeUpdata', 'SMRT0001', '/api/resourcetype/{id}', 'string', 2, 1, '0', 'admin', '2026-03-28 10:00:00', '2026-03-28', 'resource:type:updata', 'true', 0),
	('SMRT0005', 'SY0003', '查询资源类型分页', 'ResourceTypeQueryPage', 'SMRT0001', '/api/resourcetype/page', 'string', 3, 1, '0', 'admin', '2026-03-28 10:00:00', '2026-03-28', 'resource:type:query:page', 'true', 0),
	('SMRT0006', 'SY0003', '查询资源类型详情', 'ResourceTypeQueryDetails', 'SMRT0001', '/api/resourcetype/{id}', 'string', 4, 1, '0', 'admin', '2026-03-28 10:00:00', '2026-03-28', 'resource:type:query:details', 'true', 0),
	('SMU00001', 'SY0002', '用户管理', 'UserManage', 'SM000001', '/api/user', 'string', 0, 1, '0', 'admin', '2026-03-28 10:00:00', '2026-03-28', 'string', 'true', 0),
	('SMU00002', 'SY0003', '创建用户', 'UserCreate', 'SMU00001', '/api/user', 'string', 0, 1, '0', 'admin', '2026-03-28 10:00:00', '2026-03-28', 'user:create', 'true', 0),
	('SMU00003', 'SY0003', '删除用户', 'UserDelete', 'SMU00001', '/api/user/{id}', 'string', 1, 1, '0', 'admin', '2026-03-28 10:00:00', '2026-03-28', 'user:delete', 'true', 0),
	('SMU00004', 'SY0003', '更新用户', 'UserUpdata', 'SMU00001', '/api/user/{id}', 'string', 2, 1, '0', 'admin', '2026-03-28 10:00:00', '2026-03-28', 'user:updata', 'true', 0),
	('SMU00005', 'SY0003', '查询用户分页', 'UserQueryPage', 'SMU00001', '/api/user/page', 'string', 3, 1, '0', 'admin', '2026-03-28 10:00:00', '2026-03-28', 'user:query:page', 'true', 0),
	('SMU00006', 'SY0003', '查询用户详情', 'UserQueryDetails', 'SMU00001', '/api/user/{id}', 'string', 4, 1, '0', 'admin', '2026-03-28 10:00:00', '2026-03-28', 'user:query:details', 'true', 0),
	
	('SY0000000', 'SY0001', '根目录', 'root', '0', '', NULL, 1, 1, '0', 'admin', '2024-01-01 10:00:00', '2024-12-31', '', 'false', 1);
