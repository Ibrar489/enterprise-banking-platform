FROM maven:3.9.9-eclipse-temurin-21 AS builder

WORKDIR /workspace

COPY ../banking-events ./banking-events

WORKDIR /workspace/banking-events
RUN mvn clean install -DskipTests

WORKDIR /workspace/account-service
COPY . .

RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=builder /workspace/account-service/target/*.jar app.jar

EXPOSE 8082

ENTRYPOINT ["java","-jar","app.jar"]