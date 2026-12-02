# ==========================================
# Stage 1: Build the WAR file using Maven
# ==========================================
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# Copy Maven descriptor and source code
COPY pom.xml .
COPY src ./src

# Build the WAR file (skip tests for faster deployment)
RUN mvn clean package -DskipTests

# ==========================================
# Stage 2: Run on Apache Tomcat 11 (Jakarta EE 11 / Servlet 6.1)
# ==========================================
FROM tomcat:11.0-jdk21-temurin
WORKDIR /usr/local/tomcat

# Remove default Tomcat apps to keep it clean and fast
RUN rm -rf webapps/*

# Deploy the WAR file as ROOT.war (accessible at /)
COPY --from=build /app/target/*.war webapps/ROOT.war

# Expose HTTP port for Render
EXPOSE 8080

# Start Tomcat
CMD ["catalina.sh", "run"]
