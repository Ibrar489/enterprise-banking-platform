FROM maven:3.9.9-eclipse-temurin-21 AS builder


WORKDIR /workspace


# Shared library
COPY banking-events ./banking-events

RUN mvn -f banking-events/pom.xml clean install -DskipTests



# Ledger service
COPY ledger-service/pom.xml ./ledger-service/pom.xml

COPY ledger-service/src ./ledger-service/src


WORKDIR /workspace/ledger-service


RUN mvn clean package -DskipTests



# Runtime

FROM eclipse-temurin:21-jre


WORKDIR /app


COPY --from=builder /workspace/ledger-service/target/*.jar app.jar


EXPOSE 8084


ENTRYPOINT ["java","-jar","app.jar"]