create database banco_xyz;

create user 'leo'@'%' identified by '1234';

grant all on banco_xyz.* to 'leo'@'%';