FROM eclipse-temurin:21-jdk-jammy AS builder

WORKDIR /workspace
COPY pom.xml .
COPY mail-service ./mail-service

WORKDIR /workspace
RUN cd mail-service && chmod +x mvnw && ./mvnw clean package -DskipTests

FROM eclipse-temurin:21-jre-jammy
RUN addgroup --system spring && adduser --system --ingroup spring spring
USER spring:spring

WORKDIR /app
COPY --from=builder /workspace/mail-service/target/*.jar app.jar

ENV JAVA_OPTS="-XX:+UseContainerSupport -XX:InitialRAMPercentage=75.0 -XX:MaxRAMPercentage=75.0"
EXPOSE 8084
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]