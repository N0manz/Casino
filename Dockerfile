# ---------- Stage 1: Build ----------
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app

# копируем pom.xml и скачиваем зависимости (кэш)
COPY pom.xml .
RUN mvn dependency:go-offline

# копируем остальной проект и собираем
COPY . .
RUN mvn clean package -DskipTests

# ---------- Stage 2: Run ----------
FROM eclipse-temurin:17-jdk-jammy
WORKDIR /app

# копируем собранный jar
COPY --from=build /app/target/*.jar app.jar

# по желанию — если у тебя 8080
EXPOSE 8080

# убедимся, что не запускаем от root
RUN useradd -m spring
USER spring

ENTRYPOINT ["java","-jar","app.jar"]
