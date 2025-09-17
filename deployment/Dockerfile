FROM kcshbr83.kcs/docker-hub/openjdk:21-jdk
ENV TZ=Asia/Bangkok
COPY deployment/Bangkok /etc/localtime
COPY target/gm-rcm-gateway-service-0.0.1-SNAPSHOT.jar /gm-rcm-gateway-service-0.0.1-SNAPSHOT.jar
ENTRYPOINT exec java $JAVA_OPTS -jar /gm-rcm-gateway-service-0.0.1-SNAPSHOT.jar