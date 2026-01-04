# Dockerfile para la CLI (guardar en la carpeta honeyTokens-cli)

# ETAPA 1: Construir
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# ETAPA 2: Correr
FROM eclipse-temurin:21-jdk-jammy
WORKDIR /app
# Copiamos el jar generado
COPY --from=build /app/target/*.jar app.jar

# NOTA: La CLI no lleva EXPOSE porque no es un servidor web.

ENTRYPOINT ["java", "-jar", "app.jar"]