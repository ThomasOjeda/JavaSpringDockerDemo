FROM openjdk:22-jdk
ADD target/DockerizedJavaProjectDemo.jar DockerizedJavaProjectDemo.jar
ENTRYPOINT ["java", "-jar", "DockerizedJavaProjectDemo.jar"]