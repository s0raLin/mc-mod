#!/bin/bash

# 简单的构建脚本，用于手动编译Fabric模组

echo "开始编译Fabric模组..."

# 创建构建目录
mkdir -p build/classes/java/main
mkdir -p build/classes/java/client
mkdir -p build/libs

# 编译主要类
echo "编译服务端代码..."
javac -cp "~/.gradle/caches/minecraft/de/oceanlabs/mcp/mcp_config/1.21.1/mcp_config-1.21.1.jar" \
      -d build/classes/java/main \
      src/main/java/com/example/mymod/*.java \
      src/main/java/com/example/mymod/mixin/*.java

# 编译客户端类
echo "编译客户端代码..."
javac -cp "~/.gradle/caches/minecraft/de/oceanlabs/mcp/mcp_config/1.21.1/mcp_config-1.21.1.jar:build/classes/java/main" \
      -d build/classes/java/client \
      src/client/java/com/example/mymod/*.java \
      src/client/java/com/example/mymod/mixin/*.java

# 复制资源文件
echo "复制资源文件..."
cp -r src/main/resources/* build/classes/java/main/

# 创建JAR文件
echo "创建JAR文件..."
cd build/classes/java/main
jar cf ../../../libs/mymod-1.0.0.jar .
cd ../../../../

echo "构建完成！JAR文件位于: build/libs/mymod-1.0.0.jar"