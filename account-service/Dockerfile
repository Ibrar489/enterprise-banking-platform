FROM maven:3.9.9-eclipse-temurin-21 AS builder

WORKDIR /workspace

# Copy banking-events
COPY ../banking-events ./banking-events

# Install banking-events
WORKDIR /workspace/banking-events
RUN mvn clean install -DskipTests

# Copy account-service
WORKDIR /workspace/account-service
COPY . .

# Build account-service
RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=builder /workspace/account-service/target/*.jar app.jar

EXPOSE 8082

ENTRYPOINT ["java","-jar","app.jar"]