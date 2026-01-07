# 项目功能恢复计划（安全分支版）

## 1. 创建并切换开发分支
为了保证主分支（main）代码的安全，所有修改将在新分支上进行。
- **操作**: 运行 `git checkout -b feature/enable-redis-cache`
- **目的**: 隔离开发环境，如果修改出现问题，可以随时切回主分支。

## 2. 恢复 Redis 缓存机制
在确保分支切换成功后，启用核心缓存功能。
- **目标**: 启用首页推荐用户的缓存读取与写入，启用定时预热任务。
- **文件**: 
  - `src/main/java/com/niuma/langbei/controller/UserController.java`
  - `src/main/java/com/niuma/langbei/job/PreCacheJob.java`
- **操作**: 
  - 解除 `recommendUsers` 方法中 Redis 读写代码的注释。
  - 解除 `PreCacheJob` 类中 `@Scheduled` 注解及相关逻辑的注释。

## 3. 验证与测试
- **验证**: 确保项目启动无报错，调用接口能正常写入和读取 Redis 数据。
- **提醒**: 请确保本地 Redis 服务（localhost:6379）已启动，否则启动会报错。
