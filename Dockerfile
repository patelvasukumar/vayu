# Stage 1: build Vayu
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY vayu-web/pom.xml .
RUN mvn -B dependency:go-offline
COPY vayu-web/src ./src
RUN mvn -B package

# Stage 2: run Vayu
FROM ghcr.io/eclipse-ee4j/glassfish:7.0.25
COPY --from=build --chown=glassfish:glassfish /app/target/vayu-web-1.0-SNAPSHOT.war /opt/glassfish7/glassfish/domains/domain1/autodeploy/vayu.war