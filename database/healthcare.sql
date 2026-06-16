CREATE DATABASE healthcare_rbac;
USE healthcare_rbac;

CREATE TABLE users (
    userid INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50),
    password VARCHAR(100)
);

CREATE TABLE roles (
    roleid INT PRIMARY KEY AUTO_INCREMENT,
    rolename VARCHAR(50)
);

CREATE TABLE permissions (
    permissionid INT PRIMARY KEY AUTO_INCREMENT,
    permissionname VARCHAR(100)
);

CREATE TABLE user_roles (
    userid INT,
    roleid INT
);

CREATE TABLE role_permissions (
    roleid INT,
    permissionid INT
);

INSERT INTO users(username,password) VALUES
('doctor_john','john123'),
('nurse_amy','amy123'),
('admin_mark','mark123');

INSERT INTO roles(rolename) VALUES
('Doctor'),
('Nurse'),
('Admin');

INSERT INTO permissions(permissionname) VALUES
('View Records'),
('Edit Records'),
('Delete Records'),
('Manage Users');

INSERT INTO user_roles VALUES
(1,1),(2,2),(3,3);

INSERT INTO role_permissions VALUES
(1,1),(1,2),
(2,1),
(3,1),(3,2),(3,3),(3,4);