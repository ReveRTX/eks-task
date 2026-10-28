
# Stage 1: Build the Java application using Maven
FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

# Copy Maven configuration and Java source code
COPY pom.xml .
COPY src ./src

# Compile and package the application into a JAR
RUN mvn clean package -DskipTests

# Stage 2: Run the application with Java
FROM eclipse-temurin:21-jre

WORKDIR /app

# Copy the executable JAR from the build stage
COPY --from=build /app/target/java-microservice-1.0.0.jar app.jar

# The application listens on port 8080
EXPOSE 8080

# Start the Java microservice
ENTRYPOINT ["java", "-jar", "app.jar"]
