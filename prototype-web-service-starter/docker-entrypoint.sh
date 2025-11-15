#!/bin/sh

## ---JVM 启动参数---
JAVA_OPTS="-Djava.security.egd=file:/dev/./urandom"
# 判断是否存在环境变量
if [ -n "${TIME_ZONE}" ]; then
  JAVA_OPTS="${JAVA_OPTS} -Duser.timezone=${TIME_ZONE}"
else
  JAVA_OPTS="${JAVA_OPTS} -Duser.timezone=GMT+08"
fi

# 判断是否存在环境变量
if [ -n "${ACTIVE_PROFILE}" ]; then
  JAVA_OPTS="${JAVA_OPTS} -Dspring.profiles.active=${ACTIVE_PROFILE}"
else
  JAVA_OPTS="${JAVA_OPTS} -Dspring.profiles.active=prod"
fi

# 判断是否存在环境变量 JASYPT 配置加密
if [ -n "${JASYPT_PWD}" ]; then
  JAVA_OPTS="${JAVA_OPTS} -Djasypt.encryptor.password=${JASYPT_PWD}"
fi

## ---spring-boot 启动参数---
args="--logging.file.path=/logs"
# 判断是否存在环境变量SERVER_PORT
if [ -n "${SERVER_PORT}" ]; then
  args="${args} --server.port=${SERVER_PORT}"
fi

if [ -n "${APP_NAME}" ]; then
  args="${args} --spring.application.name=${APP_NAME}"
fi

if [ -n "${DISCOVERY_IP}" ]; then
  args="${args} --spring.cloud.nacos.discovery.ip=${DISCOVERY_IP}"
fi

if [ -n "${DISCOVERY_PORT}" ]; then
  args="${args} --spring.cloud.nacos.discovery.port=${DISCOVERY_PORT}"
fi

java $JAVA_OPTS -jar /app.jar $args