FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# 拷贝本地构建好的 JAR
COPY target/*.jar app.jar

ENTRYPOINT ["java", "-jar", "/app/app.jar"]