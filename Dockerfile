# Stage 1: Build the application
FROM eclipse-temurin:25-jdk-noble AS build

WORKDIR /app

COPY .mvn/ .mvn/
COPY mvnw pom.xml ./

RUN chmod +x mvnw

RUN ./mvnw -B dependency:go-offline

COPY src/ src/

RUN ./mvnw -B clean package -DskipTests

# Stage 2: Run the application
FROM eclipse-temurin:25-jre-noble

WORKDIR /app

COPY --from=build /app/target/TaskFlow-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8082

USER 10001:10001

ENTRYPOINT ["java", "-jar", "app.jar"]