FROM eclipse-temurin:26-jdk
WORKDIR /app
COPY . /app
RUN apt-get update && apt-get install -y ant
RUN ant jar
RUN ls -lh dist/
CMD ["java", "-jar", "dist/gestor_citas.jar"]
