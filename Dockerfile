FROM eclipse-temurin:17
COPY target/septapp.jar septapp.jar
EXPOSE 8080
CMD [ "java","-jar","septapp.jar" ]