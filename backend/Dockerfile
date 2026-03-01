# ---- Build Stage ----
FROM maven:3.9-eclipse-temurin-17-alpine AS build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline -B
COPY src ./src
RUN mvn clean package -DskipTests -B

# ---- Runtime Stage ----
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# 时区
RUN apk add --no-cache tzdata \
    && cp /usr/share/zoneinfo/Asia/Shanghai /etc/localtime \
    && echo "Asia/Shanghai" > /etc/timezone

COPY --from=build /app/target/*.jar app.jar

# 日志目录
RUN mkdir -p /var/log/learning-recommend

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar", \
    "-Xms512m", "-Xmx512m", \
    "--spring.profiles.active=prod"]
