FROM maven:3.9-eclipse-temurin-25 AS build

WORKDIR /backend

COPY . .

RUN mvn clean compile package

FROM eclipse-temurin:25-jre-alpine AS runner

WORKDIR /backend

COPY --from=build /backend/target/*.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]