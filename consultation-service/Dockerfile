FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml ./pom.xml
RUN mvn install -N -B
COPY consultation-service/pom.xml ./consultation-service/pom.xml
COPY consultation-service/src ./consultation-service/src
RUN cd consultation-service && mvn clean package -DskipTests -B

FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY --from=build /app/consultation-service/target/*.jar app.jar
ENTRYPOINT ["java","-jar","/app/app.jar"]
