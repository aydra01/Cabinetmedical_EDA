FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml ./pom.xml
RUN mvn install -N -B
COPY patient-service/pom.xml ./patient-service/pom.xml
COPY patient-service/src ./patient-service/src
RUN cd patient-service && mvn clean package -DskipTests -B

FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY --from=build /app/patient-service/target/*.jar app.jar
ENTRYPOINT ["java","-jar","/app/app.jar"]