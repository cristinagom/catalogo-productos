FROM eclipse-temurin:25-jdk AS compilacion
WORKDIR /proyecto
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
COPY catalogo/ catalogo/
COPY mongodb/pom.xml mongodb/pom.xml
RUN ./mvnw -B -ntp -pl catalogo package -DskipTests

FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=compilacion /proyecto/catalogo/target/catalogo-1.0.0.jar /app/catalogo.jar
USER 10001:10001
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/catalogo.jar"]
