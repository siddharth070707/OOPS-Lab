# OOP Lab (CS23322) - Veerla Nikhil Siddharth - 2117250020503

FROM ubuntu:24.04

ENV DEBIAN_FRONTEND=noninteractive \
    LANG=C.UTF-8

RUN apt-get update && apt-get install -y --no-install-recommends \
        openjdk-21-jdk \
        openjfx libopenjfx-jni \
        libxext6 libxrender1 libxtst6 libxi6 libgl1 libgtk-3-0 \
        fonts-dejavu-core libasound2t64 \
        curl ca-certificates \
    && rm -rf /var/lib/apt/lists/*

# MySQL JDBC driver for Exp11_JDBC
RUN mkdir -p /lab/lib && curl -fsSL -o /lab/lib/mysql-connector-j-9.1.0.jar \
        https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/9.1.0/mysql-connector-j-9.1.0.jar

COPY . /lab
WORKDIR /lab

RUN sed -i 's/\r$//' docker/*.sh \
    && chmod +x docker/*.sh \
    && /lab/docker/build.sh

RUN useradd -m student && chown -R student /lab
USER student

ENTRYPOINT ["/lab/docker/run.sh"]
