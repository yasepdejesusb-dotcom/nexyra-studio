FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY dist/gestor_citas.jar /app/app.jar
COPY mysql-connector-j-8.3.0.jar /app/mysql.jar
CMD ["java", "-cp", "app.jar:mysql.jar", "gestor_citas.paginas.login"]
