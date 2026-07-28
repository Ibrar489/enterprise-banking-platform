FROM maven:3.9.9-eclipse-temurin-21 AS builder

WORKDIR /app

# Build banking-events first
COPY banking-events ./banking-events
RUN mvn -f banking-events/pom.xml clean install -DskipTests

# Build ledger-service
COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8084

ENTRYPOINT ["java","-jar","app.jar"]