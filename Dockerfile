FROM openjdk:11-jre-slim
COPY target/college-admission-system-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
