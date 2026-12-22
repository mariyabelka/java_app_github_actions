FROM --platform=$BUILDPLATFORM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /src
COPY pom.xml .
COPY src/ src/
RUN --mount=type=cache,target=/root/.m2 mvn -B -ntp verify

FROM eclipse-temurin:21-jre AS runtime
WORKDIR /app
COPY --from=build /src/target/pace.jar .
USER 10001:10001
ENTRYPOINT ["java", "-jar", "/app/pace.jar"]
