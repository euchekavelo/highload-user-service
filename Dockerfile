# -------- STAGE 1: Сборка --------
FROM gradle:8.10-jdk23-alpine as builder
WORKDIR /build
COPY . .
RUN chmod +x ./gradlew
RUN ./gradlew clean bootJar -x test --no-daemon


FROM eclipse-temurin:23-jre-alpine
RUN mkdir /app
COPY --from=builder /build/build/libs/*.jar /app/highload-user-service.jar
EXPOSE 8080
WORKDIR /app
CMD java -XX:+UseZGC -Xms4g -Xmx4g -XX:+AlwaysPreTouch -jar highload-user-service.jar