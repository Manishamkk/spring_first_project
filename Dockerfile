FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/app.jar app.jar
EXPOSE 6666
ENTRYPOINT [ "java","-jar", "app.jar"]