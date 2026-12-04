FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY . /app
RUN apt-get update && apt-get install -y ant wget
RUN ant jar
RUN ls -lh dist/
CMD ["java", "-jar", "dist/gestor_citas.jar"]
