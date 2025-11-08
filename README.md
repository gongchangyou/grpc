# 命令
1. 基于proto文件在build文件夹生成abstract class GreeterImplBase 和 Builder
```
# 使用 Gradle Wrapper（推荐）
./gradlew generateProto

# 或者执行完整的构建（会自动生成）
./gradlew build
```
2. 启动service GrpcServer main
3. 执行 客户端 调用  ./gradlew runClient --args="Alice" ,可以看到服务端回复
```
服务端回复: 你好, Alice!
```