FROM openjdk:26-ea-jdk-slim

WORKDIR /app

COPY target/produk-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "app.jar"]