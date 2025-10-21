FROM eclipse-temurin:17-jdk AS build

WORKDIR /build

COPY backend /build/backend

RUN apt-get update && apt-get install -y maven

WORKDIR /build/backend
RUN mvn clean package

FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY --from=build /build/backend/target/java-server-1.0.0.jar /app/java-server.jar

EXPOSE 8080

HEALTHCHECK --interval=30s --timeout=10s --retries=3 \
  CMD curl --fail http://localhost:8080/health || exit 1


CMD ["java", "-jar", "java-server.jar"]
