# =========================================================================
# ETAPA 1: Construcción (Builder)
# Usa una imagen con Maven y JDK 21 para compilar el proyecto.
# =========================================================================
FROM maven:3.9-eclipse-temurin-21 AS builder

# Establece el directorio de trabajo dentro del contenedor.
WORKDIR /app

# Copia solo el pom.xml para aprovechar el caché de Docker.
# Si las dependencias no cambian, Docker reutilizará esta capa.
COPY pom.xml .

# Descarga todas las dependencias del proyecto.
RUN mvn dependency:go-offline

# Copia el resto del código fuente del proyecto.
COPY src ./src

# Compila y empaqueta la aplicación en un archivo .jar, saltando los tests.
# El JAR se creará en el directorio /app/target/
RUN mvn package -DskipTests


# =========================================================================
# ETAPA 2: Ejecución (Runtime)
# Usa una imagen ligera solo con el JRE de Java 21 para ejecutar la app.
# =========================================================================
FROM eclipse-temurin:21-jre-alpine

# Establece el directorio de trabajo.
WORKDIR /app

# Argumento para el nombre del archivo JAR generado en la etapa anterior.
# El nombre se basa en el artifactId y version de tu pom.xml.
ARG JAR_FILE=target/demo-0.0.1-SNAPSHOT.jar

# Copia el archivo .jar desde la etapa 'builder' a la imagen final.
# Se renombra a app.jar para simplificar el comando de ejecución.
COPY --from=builder /app/${JAR_FILE} app.jar

# Expone el puerto 8080, que es el puerto por defecto de Spring Boot.
EXPOSE 8080

# Comando para ejecutar la aplicación cuando se inicie el contenedor.
ENTRYPOINT ["java", "-jar", "app.jar"]