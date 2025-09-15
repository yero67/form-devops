# Use an official Maven image as the base image
FROM maven:3.8.5-openjdk-17-slim AS build

LABEL authors="yeromarley"

RUN mkdir /usr/src/springboot

WORKDIR /usr/src/springboot

# Copy the pom.xml and the project files to the container
COPY pom.xml .

COPY src ./src

# Build the application using Maven
RUN mvn clean package spring-boot:repackage

# Use an official OpenJDK image as the base image
FROM openjdk:17-jdk-slim

WORKDIR /usr/src/springboot

# Copy the built JAR file from the previous stage to the container
COPY --from=build /usr/src/springboot/target/*.jar .

# Set the command to run the application
ENTRYPOINT ["java", "-jar", "my_spring_boot.jar"]