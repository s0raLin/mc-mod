# MyMod - Minecraft 1.21.1 Fabric模组

这是一个为Minecraft 1.21.1版本开发的Fabric模组示例。

## 功能特性

- 玩家加入/离开服务器的消息广播
- `/hello` 命令用于向玩家问好
- 客户端按键绑定（默认H键）显示问候消息
- Mixin示例：玩家生成时的欢迎消息
- 多语言支持（英文/中文）

## 命令

- `/hello` - 向自己问好
- `/hello <玩家名>` - 向指定玩家问好

## 按键绑定

- `H` - 在客户端显示问候消息（可在设置中修改）

## 安装要求

- Minecraft 1.21.1
- Fabric Loader 0.16.0+
- Fabric API
- Java 21+

## 安装

1. 确保你已安装Fabric Loader
2. 将编译好的JAR文件放入`.minecraft/mods`文件夹
3. 启动游戏

## 构建

### 使用Gradle构建（推荐）

首次运行时，Gradle会自动下载所需的依赖项，这可能需要几分钟时间：

```bash
./gradlew build
```

编译后的JAR文件将在`build/libs`文件夹中生成。

### 其他Gradle任务

```bash
# 清理构建文件
./gradlew clean

# 仅编译，不运行测试
./gradlew compileJava

# 查看所有可用任务
./gradlew tasks
```

### 注意事项

- 首次构建时，Gradle会下载Minecraft、Fabric API等依赖项，需要良好的网络连接
- 如果构建失败，请确保Java 21已正确安装
- 构建过程中会自动应用Yarn映射和Fabric Loom插件

## 开发环境

- Java 21
- Gradle 8.10+
- Fabric Loader 0.16.9
- Fabric API 0.110.0+1.21.1
- Yarn Mappings 1.21.1+build.3

## 项目结构

- `src/main/java/com/example/mymod/` - 主要Java代码
  - `MyMod.java` - 服务端入口点
  - `MyModClient.java` - 客户端入口点
  - `mixin/` - Mixin类
- `src/main/resources/` - 资源文件
  - `fabric.mod.json` - 模组配置
  - `mymod.mixins.json` - Mixin配置
  - `assets/mymod/lang/` - 语言文件

## 技术特性

- **Fabric API集成** - 使用现代Fabric API
- **Mixin支持** - 示例Mixin用于修改游戏行为
- **客户端/服务端分离** - 正确的入口点分离
- **多语言支持** - 英文和中文语言文件
- **按键绑定** - 客户端按键处理

## 许可证

此项目仅供学习和参考使用。