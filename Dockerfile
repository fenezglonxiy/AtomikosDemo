# --- STAGE 1: Build Stage ---
# Use a Maven image with JDK 17 to compile the code
FROM maven:3.9.6-eclipse-temurin-17-alpine AS build
WORKDIR /app

# 1. Copy the pom.xml first to fetch dependencies.
# This layer is cached unless pom.xml changes.
COPY pom.xml .
RUN mvn dependency:go-offline -B

# 2. Copy the source code and build the application
COPY src ./src
RUN mvn clean package -DskipTests

# --- STAGE 2: Runtime Stage ---
# Use a slim JRE image for the final container
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# 3. Copy only the built JAR from the build stage
# The wildcard *.jar handles versioning (e.g., app-0.0.1-SNAPSHOT.jar)
COPY --from=build /app/target/*.jar app.jar

# 4. Expose the port (WebFlux default is 8080)
EXPOSE 8080

# 5. Run the application
# We use -Djava.security.egd to speed up Tomcat/Netty startup in Docker
ENTRYPOINT ["java", "-Djava.security.egd=file:/dev/./urandom", "-jar", "app.jar"]