# 更新日志 (2023年5月12日10:54)

## 主要更新

### Gradle和构建配置更新
- 更新Gradle版本至8.2
- 更新Android Gradle插件版本至8.2.0
- 使用Google Maven和Maven Central替代jcenter和阿里云镜像
- 增加compileSdk和targetSdk至34
- 增加minSdk至24
- 使用Java 8兼容性

### 库依赖更新
- 从android.support库迁移至AndroidX
- 更新Glide至4.16.0
- 更新OkHttp至4.12.0
- 更新GSON至2.10.1
- 移除LitePal ORM框架，替换为原生SQLite数据库
- 添加Material Components库1.11.0
- 添加androidx.preference库1.2.1

### 代码优化
- 移除所有类型转换的findViewById
- 更新SharedPreferences中的commit()为apply()
- 更新PendingIntent的创建（添加FLAG_IMMUTABLE标志）
- 使用WeatherDatabaseManager统一管理SQLite数据库操作
- 实现单例模式优化数据库连接管理

### 新增配置文件
- 添加数据提取规则配置（data_extraction_rules.xml）
- 添加备份规则配置（backup_rules.xml）
- 添加Material主题配置（themes.xml）

## 适配Android高版本
- 添加适用于Android 12+的配置
- 更新所有Activity以支持Android最新版本
- 提高应用安全性和性能

## 数据库转换
- 从LitePal ORM框架转换为原生SQLite
- 创建WeatherDatabaseHelper管理数据库创建和版本更新
- 创建WeatherDatabaseManager封装所有数据库操作
- 更新Utility工具类中的数据处理方法
- 修改ChooseAreaFragment适配新的数据库操作方式
- 确保图片存储在SQLite数据库中以二进制形式保存 