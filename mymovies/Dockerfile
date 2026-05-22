FROM eclipse-temurin:25-jre-alpine AS runner

WORKDIR /backend

COPY mymovies/weather-back.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar", "--spring.profiles.active=local"]