FROM java:openjdk:8-jre-buster
# 1. 创建非root用户和组
RUN groupadd -r app && useradd -r -g app app
#FROM java:openjdk:8-jre-buster
VOLUME /logs
ADD ./target/ai-center-server.jar /app.jar
# 拷贝启动脚本
COPY ./docker-entrypoint.sh /
#RUN chmod +x /docker-entrypoint.sh
WORKDIR /
RUN chmod +x docker-entrypoint.sh
RUN chown -R app:app /app /logs
USER app
ENTRYPOINT ["sh", "docker-entrypoint.sh"]