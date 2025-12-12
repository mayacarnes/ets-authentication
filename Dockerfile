# Use a JDK image
FROM eclipse-temurin:25-jdk-jammy

# Set working directory
WORKDIR /app

# Copy jar file
COPY build/libs/ETS-0.0.1-SNAPSHOT.jar app.jar

# Expose port (match your Spring Boot port)
EXPOSE 8082

# Run the application
ENTRYPOINT ["java","-jar","/app/app.jar"]




