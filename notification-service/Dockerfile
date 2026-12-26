FROM eclipse-temurin:19-jre-alpine
WORKDIR /app
COPY target/notification-service-*.jar app.jar
EXPOSE 8083
ENTRYPOINT ["java", "-jar", "app.jar"]