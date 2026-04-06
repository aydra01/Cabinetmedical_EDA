FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml ./pom.xml
RUN mvn install -N -B
COPY medecin-service/pom.xml ./medecin-service/pom.xml
COPY medecin-service/src ./medecin-service/src
RUN cd medecin-service && mvn clean package -DskipTests -B

FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY --from=build /app/medecin-service/target/*.jar app.jar
ENTRYPOINT ["java","-jar","/app/app.jar"]