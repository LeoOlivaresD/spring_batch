FROM mysql/mysql-server:latest



ENV MYSQL_ROOT_PASSWORD=password

ENV MYSQL_DATABASE=banco_xyz

ENV MYSQL_USER=leo

ENV MYSQL_PASSWORD=1234

COPY ./create.sql /docker-entrypoint-initdb-d/