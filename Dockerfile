# Use a lightweight JDK base
FROM eclipse-temurin:21-jdk-alpine

# Set working directory
WORKDIR /app

# Add JAR to container
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar

# Run the app
ENTRYPOINT ["java","-jar","/app/app.jar"]
