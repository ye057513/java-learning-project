FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

# COPY 在构建镜像时执行，把本机 target 下的 jar 复制进镜�?COPY learning.jar app.jar

# EXPOSE 只是声明端口，实际映射由 docker run -p �?compose 控制
EXPOSE 8080

# ENTRYPOINT 是容器启动时执行的命令，不可�?docker run 后面的命令覆�?ENTRYPOINT ["java", "-jar", "/app/app.jar"]


