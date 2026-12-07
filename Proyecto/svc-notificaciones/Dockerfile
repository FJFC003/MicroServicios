FROM maven:3.9-eclipse-temurin-17
WORKDIR /project
COPY . .
RUN mvn clean package -DskipTests
EXPOSE 8082
CMD ["java", "-jar", "target/svc-notificaciones-0.0.1-SNAPSHOT.jar"]