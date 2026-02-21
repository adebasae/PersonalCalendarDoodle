FROM eclipse-temurin:21-jdk AS build
WORKDIR /app

# Copiar archivos de Maven
COPY pom.xml .
COPY src ./src

# Construir la aplicación
RUN apt-get update && apt-get install -y maven
RUN mvn clean package -DskipTests

# Etapa de runtime
FROM eclipse-temurin:21-jre
WORKDIR /app

# Copiar el JAR desde la etapa de build
COPY --from=build /app/target/PersonalCalendarDoodle-1.0.0.jar app.jar

# Exponer el puerto
EXPOSE 8080

# Variables de entorno
ENV SPRING_PROFILES_ACTIVE=prod

# Ejecutar la aplicación
ENTRYPOINT ["java", "-jar", "app.jar"]

