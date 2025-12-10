# Dockerfile for Auth Service
FROM eclipse-temurin:25-jdk AS build
WORKDIR /app

# Copy Gradle wrapper files first
COPY gradle ./gradle
COPY gradlew ./
RUN chmod +x gradlew

# Copy Gradle files
COPY build.gradle settings.gradle ./

# Copy source code
COPY src ./src

# Build the application using Gradle wrapper (skip tests for faster build)
# Note: Using Java 25 JDK for building, Gradle wrapper will use it
RUN ./gradlew build -x test --no-daemon

# Runtime stage - use JDK to get jar command
FROM eclipse-temurin:25-jdk
WORKDIR /app

# Copy the built JAR
COPY --from=build /app/build/libs/ETS-0.0.1-SNAPSHOT.jar app.jar

# Expose Auth Service port
EXPOSE 8083

# Extract JAR and run Auth Service (using jar command which comes with JDK)
ENTRYPOINT ["sh", "-c", "jar -xf app.jar && java -cp '.:BOOT-INF/classes:BOOT-INF/lib/*' org.example.authentication.AuthServiceApplication --spring.profiles.active=auth"]

