FROM eclipse-temurin:17-jdk-alpine

# Set working directory
WORKDIR /app

# Copy your built jar into the container
COPY target/*.jar app.jar

# Expose Spring Boot default port
EXPOSE 8080

# Run the app
ENTRYPOINT ["java", "-jar", "app.jar"]
