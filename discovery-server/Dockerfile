FROM eclipse-temurin:19-jre-alpine
WORKDIR /app
COPY target/discovery-server-*.jar app.jar
EXPOSE 8888
ENTRYPOINT ["java", "-jar", "app.jar"]