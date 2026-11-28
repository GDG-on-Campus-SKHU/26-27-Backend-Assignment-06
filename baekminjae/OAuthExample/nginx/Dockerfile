FROM nginx:latest

WORKDIR /nginx

COPY  nginx.conf nginx.conf

RUN apt update \
    && apt install -y certbot python3-certbot-nginx
