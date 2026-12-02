
FROM amazoncorretto:17

COPY ./target/semApp.jar /tmp/semApp.jar

WORKDIR /tmp

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "semApp.jar"]

CMD ["db:3306", "30000"]
