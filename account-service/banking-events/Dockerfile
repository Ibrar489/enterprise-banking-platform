# ==============================
# Stage 1 - Build
# ==============================
FROM maven:3.9.9-eclipse-temurin-21 AS builder

# Workspace
WORKDIR /workspace

# ------------------------------------------------
# Build banking-events first
# ------------------------------------------------
COPY banking-events ./banking-events

WORKDIR /workspace/banking-events

RUN mvn clean install -DskipTests

# ------------------------------------------------
# Build account-service
# ------------------------------------------------
WORKDIR /workspace/account-service

COPY pom.xml .

COPY src ./src

RUN mvn clean package -DskipTests

# ==============================
# Stage 2 - Runtime
# ==============================
FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=builder /workspace/account-service/target/*.jar app.jar

EXPOSE 8082

ENTRYPOINT ["java","-jar","app.jar"]