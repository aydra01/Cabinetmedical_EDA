FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml ./pom.xml
RUN mvn install -N -B
COPY rendezvous-service/pom.xml ./rendezvous-service/pom.xml
COPY rendezvous-service/src ./rendezvous-service/src
RUN cd rendezvous-service && mvn clean package -DskipTests -B

FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY --from=build /app/rendezvous-service/target/*.jar app.jar
ENTRYPOINT ["java","-jar","/app/app.jar"]