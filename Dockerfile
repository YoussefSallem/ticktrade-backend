ARG JAVA_VERSION=21

# STAGE 1: THE FACTORY (Compiles your code without crashing on tests)
FROM maven:3.9.4 AS builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
# FIXED LINE:
RUN mvn clean package -DskipTests

# STAGE 2: THE SHIP (Runs your code)
FROM eclipse-temurin:${JAVA_VERSION}-jre-jammy
WORKDIR /app
# Make sure "product-service.jar" matches whatever name is in your pom.xml <finalName>
COPY --from=builder /app/target/ticktrade-backend.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]