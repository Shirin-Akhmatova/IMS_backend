FROM openjdk:17
COPY target/intern-management-system-*.jar app.jar
EXPOSE 5050
ENTRYPOINT ["java", "-jar", "/app/app.jar"]