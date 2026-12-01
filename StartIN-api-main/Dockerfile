# ---------- Etapa 1: build do JAR com Maven + Java 21 ----------
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

COPY pom.xml .
RUN mvn -B -q dependency:go-offline

COPY src ./src
RUN mvn -B -q clean package -DskipTests

# ---------- Etapa 2: imagem final enxuta (Alpine JRE) ----------
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

ENV TZ=America/Sao_Paulo
ENV JAVA_OPTS="-Xms16m -Xmx160m -XX:MaxMetaspaceSize=96m -XX:ReservedCodeCacheSize=24m -XX:TieredStopAtLevel=1 -XX:CICompilerCount=1 -XX:ActiveProcessorCount=1 -XX:MaxDirectMemorySize=16m -Xss256k -XX:+UseSerialGC -XX:MinHeapFreeRatio=5 -XX:MaxHeapFreeRatio=15 -XX:+ExitOnOutOfMemoryError -Djdk.nio.maxCachedBufferSize=262144 -Duser.timezone=America/Sao_Paulo -Dfile.encoding=UTF-8"

COPY --from=build /app/target/startin-api-1.0.0.jar app.jar

EXPOSE 8080

# Railway injeta PORT; localmente usa 8080
ENTRYPOINT ["sh", "-c", "exec java $JAVA_OPTS -Dserver.port=${PORT:-8080} -jar app.jar"]
