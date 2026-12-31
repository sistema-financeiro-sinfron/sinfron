# Monta no processador de quem constrói. O resultado é igual em qualquer processador.
FROM --platform=$BUILDPLATFORM eclipse-temurin:25-jdk AS montagem
WORKDIR /app
COPY .mvn .mvn
COPY mvnw pom.xml ./
RUN ./mvnw -B dependency:go-offline
COPY src src
RUN ./mvnw -B package -DskipTests

FROM eclipse-temurin:25-jre
WORKDIR /app
RUN useradd --system sinfron
USER sinfron
COPY --from=montagem /app/target/api-sinfron.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
