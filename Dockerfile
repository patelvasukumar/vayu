# Stage 1: build Vayu
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY vayu-web/pom.xml .
RUN mvn -B dependency:go-offline
COPY vayu-web/src ./src
RUN mvn -B package

# Stage 2: run Vayu
FROM ghcr.io/eclipse-ee4j/glassfish:7.0.25
ADD --chown=glassfish:glassfish https://repo1.maven.org/maven2/org/postgresql/postgresql/42.7.8/postgresql-42.7.8.jar /opt/glassfish7/glassfish/domains/domain1/lib/
COPY docker/glassfish-db.asadmin /tmp/glassfish-db.asadmin
RUN asadmin --interactive=false multimode -f /tmp/glassfish-db.asadmin
RUN mkdir -p custom && echo 'sed -i "s/SET_AT_START/$DB_PASSWORD/" glassfish/domains/domain1/config/domain.xml' > custom/init.sh
COPY --from=build --chown=glassfish:glassfish /app/target/vayu-web-1.0-SNAPSHOT.war /opt/glassfish7/glassfish/domains/domain1/autodeploy/vayu.war