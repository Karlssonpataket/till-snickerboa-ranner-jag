drop database if exists vetclinic;
create database vetclinic;
use vetclinic;

create table owner(
                      owner_id smallint primary key auto_increment,
                      name varchar(255),
                      phonenumber varchar(255)
);

create table pet(
                    pet_id smallint primary key auto_increment,
                    name varchar (255),
                    species varchar(255)
);

create table visit(
                      visit_id smallint primary key auto_increment,
                      visit_date date,
                      diagnosis varchar (255),
                      fee decimal(10,2)
);

