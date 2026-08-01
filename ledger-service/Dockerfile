FROM maven:3.9.9-eclipse-temurin-21 AS builder


WORKDIR /workspace


# Copy shared library
COPY ../banking-events ./banking-events


# Install shared library into Maven repository
RUN mvn -f banking-events/pom.xml clean install -DskipTests



# Copy ledger service
COPY . ./ledger-service


WORKDIR /workspace/ledger-service


RUN mvn clean package -DskipTests



# ==============================
# Runtime Image
# ==============================

FROM eclipse-temurin:21-jre


WORKDIR /app


COPY --from=builder /workspace/ledger-service/target/*.jar app.jar


EXPOSE 8084


ENTRYPOINT ["java","-jar","app.jar"]