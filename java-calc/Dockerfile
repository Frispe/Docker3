FROM ubuntu:22.04
ENV DEBIAN_FRONTEND=noninteractive

RUN apt-get update && apt-get install -y \
    openjdk-17-jdk \
    xvfb x11vnc novnc websockify fluxbox \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /app
COPY Calculator.java .
RUN javac -encoding UTF-8 Calculator.java

RUN echo "#!/bin/bash\n\
Xvfb :1 -screen 0 800x600x16 &\n\
sleep 2\n\
fluxbox &\n\
x11vnc -display :1 -nopw -listen localhost -xkb -forever &\n\
/usr/share/novnc/utils/launch.sh --vnc localhost:5900 --listen 8080 &\n\
DISPLAY=:1 java Calculator" > /start.sh && chmod +x /start.sh

EXPOSE 8080
CMD ["/start.sh"]