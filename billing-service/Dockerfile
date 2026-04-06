FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml ./pom.xml
RUN mvn install -N -B
COPY billing-service/pom.xml ./billing-service/pom.xml
COPY billing-service/src ./billing-service/src
RUN cd billing-service && mvn clean package -DskipTests -B

FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY --from=build /app/billing-service/target/*.jar app.jar
ENTRYPOINT ["java","-jar","/app/app.jar"]
