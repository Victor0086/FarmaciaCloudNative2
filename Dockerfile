# Dockerfile para Spring Boot + Oracle Wallet
FROM eclipse-temurin:17-jdk-alpine

VOLUME /tmp
WORKDIR /app

# Copia el jar generado
COPY target/*.jar app.jar

# Copia el wallet de Oracle
COPY Wallet_V3WNBOR2F53IJUPT /app/wallet

# Variables de entorno para Oracle
ENV ORACLE_USER=Admin
ENV ORACLE_PASS=Duocuc..2025
ENV ORACLE_JDBC_URL=jdbc:oracle:thin:@v3wnbor2f53ijupt_high?TNS_ADMIN=/app/wallet

EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]
