# Use official Tomcat image (Tomcat 10 + JDK 21)
FROM tomcat:10.1-jdk21-temurin

# (Optional) remove default ROOT app
RUN rm -rf /usr/local/tomcat/webapps/ROOT

# Copy your WAR into Tomcat
# This expects: target/hospital-web-app.war
COPY target/hospital-web-app.war /usr/local/tomcat/webapps/hospital-web-app.war

# Expose Tomcat HTTP port
EXPOSE 8080

# Start Tomcat
CMD ["catalina.sh", "run"]
