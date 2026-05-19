FROM maven:3.9.14-amazoncorretto-21 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

FROM amazoncorretto:21.0.6
WORKDIR /app
COPY --from=build /app/target/*.jar config-server.jar
COPY --from=build /app/config-repo config-repo
ENTRYPOINT ["java", "-jar", "config-server.jar"]