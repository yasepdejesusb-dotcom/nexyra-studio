FROM eclipse-temurin:26-jdk
WORKDIR /app
COPY . /app
RUN mkdir -p lib dist
RUN apt-get update && apt-get install -y wget
RUN wget -q https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/8.3.0/mysql-connector-j-8.3.0.jar -O lib/mysql-connector-j-8.3.0.jar
RUN wget -q https://repo1.maven.org/maven2/org/netbeans/external/AbsoluteLayout/RELEASE180/AbsoluteLayout-RELEASE180.jar -O lib/AbsoluteLayout.jar || wget -q https://repo1.maven.org/maven2/org/netbeans/api/org-netbeans-lib-awtextra/RELEASE180/org-netbeans-lib-awtextra-RELEASE180.jar -O lib/AbsoluteLayout.jar
RUN ls -lh lib/
RUN mkdir -p build/classes
RUN find src -name "*.java" > /tmp/sources.txt
RUN javac -d build/classes -cp "lib/*" @/tmp/sources.txt
RUN cp -r src/* build/classes/ 2>/dev/null || true
RUN echo "Main-Class: gestor_citas.login" > /tmp/manifest.txt && echo "Class-Path: lib/mysql-connector-j-8.3.0.jar lib/AbsoluteLayout.jar" >> /tmp/manifest.txt
RUN jar cfm dist/gestor_citas.jar /tmp/manifest.txt -C build/classes .
RUN ls -lh dist/ lib/
CMD ["java", "-jar", "dist/gestor_citas.jar"]
