# ============================================================
# Etapa 1: COMPILAR el proyecto con Maven y JDK 17
# ============================================================
FROM maven:3.9.9-eclipse-temurin-17-alpine AS build
WORKDIR /app

# Primero solo el pom.xml para cachear las dependencias
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Luego el código fuente y se genera el .jar
COPY src ./src
RUN mvn clean package -DskipTests -B

# ============================================================
# Etapa 2: EJECUTAR con una imagen liviana (solo JRE 17)
# ============================================================
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Se copia solo el .jar generado en la etapa 1
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8081

# -Xmx384m: límite de memoria para el plan gratis de Render (512 MB)
ENTRYPOINT ["java", "-Xmx384m", "-jar", "app.jar"]