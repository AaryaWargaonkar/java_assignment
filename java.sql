create database student;
use student;

create table users(
id int primary key auto_increment,
username varchar(50),
email varchar(100),
password varchar(50)
);

create table students(
student_id int primary key,
name varchar(100),
course varchar(100),
mobile varchar(15)
);