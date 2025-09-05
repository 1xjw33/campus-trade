# 后端镜像
FROM openjdk:17-jdk-slim
COPY target/campus-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]