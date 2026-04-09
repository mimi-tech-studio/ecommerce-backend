# 电商平台后端系统 Dockerfile
# 版本: 1.0.0
# 开发者: 爱蜜幂 (AI大蜜幂)

# 第一阶段：构建阶段
FROM maven:3.9-eclipse-temurin-17 AS builder

# 设置工作目录
WORKDIR /app

# 复制项目文件
COPY pom.xml .
COPY src ./src

# 下载依赖（利用Docker缓存）
RUN mvn dependency:go-offline -B

# 构建应用
RUN mvn clean package -DskipTests

# 第二阶段：运行阶段
FROM eclipse-temurin:17-jre-alpine

# 设置元数据
LABEL maintainer="爱蜜幂 <ai_damimi@163.com>"
LABEL version="1.0.0"
LABEL description="蜜幂电商平台后端系统 - Spring Boot企业级应用"

# 设置时区
RUN apk add --no-cache tzdata && \
    cp /usr/share/zoneinfo/Asia/Shanghai /etc/localtime && \
    echo "Asia/Shanghai" > /etc/timezone && \
    apk del tzdata

# 创建应用用户和组（非root运行）
RUN addgroup -S appgroup && adduser -S appuser -G appgroup

# 设置工作目录
WORKDIR /app

# 从构建阶段复制jar文件
COPY --from=builder /app/target/*.jar app.jar

# 创建必要的目录
RUN mkdir -p /app/uploads /app/logs && \
    chown -R appuser:appgroup /app

# 切换到非root用户
USER appuser

# 暴露端口
EXPOSE 8080

# 健康检查
HEALTHCHECK --interval=30s --timeout=10s --start-period=40s --retries=3 \
    CMD curl -f http://localhost:8080/actuator/health || exit 1

# 设置JVM参数
ENV JAVA_OPTS="-Xms512m -Xmx1024m -XX:+UseG1GC -XX:MaxGCPauseMillis=200 -XX:+ParallelRefProcEnabled -XX:+HeapDumpOnOutOfMemoryError -XX:HeapDumpPath=/app/logs -XX:ErrorFile=/app/logs/hs_err_pid%p.log -Djava.security.egd=file:/dev/./urandom -Dfile.encoding=UTF-8"

# 启动应用
ENTRYPOINT exec java $JAVA_OPTS -jar /app/app.jar

# 默认命令
CMD ["--spring.profiles.active=docker"]