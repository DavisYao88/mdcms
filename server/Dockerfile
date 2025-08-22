# 使用官方Maven镜像构建jar包
FROM maven:3.8.5-openjdk-17 AS build

WORKDIR /app

# 复制pom.xml和源代码
COPY pom.xml .
COPY src ./src

# 构建jar包
RUN mvn clean package -DskipTests

# 使用eclipse-temurin运行jar包
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# 从构建阶段复制jar包
COPY --from=build /app/target/*.jar app.jar

RUN ln -sf /usr/share/zoneinfo/Asia/Shanghai /etc/localtime \
    && echo 'Asia/Shanghai' > /etc/timezone
# 暴露端口
EXPOSE 9200

# 运行jar包
ENTRYPOINT ["java", "-jar", "app.jar"]