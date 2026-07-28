FROM maven:3.9.9-eclipse-temurin-21 AS builder

WORKDIR /workspace

# Install banking-events first
COPY banking-events ./banking-events

RUN mvn -f banking-events/pom.xml clean install -DskipTests

# Copy notification service
COPY notification-service ./notification-service

WORKDIR /workspace/notification-service

RUN mvn clean package -DskipTests

# ---------------- Runtime ----------------

FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=builder /workspace/notification-service/target/*.jar app.jar

EXPOSE 8085

ENTRYPOINT ["java","-jar","app.jar"]