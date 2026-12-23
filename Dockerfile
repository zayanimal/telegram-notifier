FROM eclipse-temurin:25-jre

WORKDIR /app
COPY target/telegram-notifier-*.jar /app/app.jar

USER 10001:10001
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
