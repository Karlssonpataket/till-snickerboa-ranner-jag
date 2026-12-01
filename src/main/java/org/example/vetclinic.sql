drop database if exists vetclinic;
create database vetclinic;
use vetclinic;

create table owner(
                      owner_id smallint primary key auto_increment,
                      name varchar(255),
                      phonenumber varchar(255) unique
);

create table pet(
                    pet_id smallint primary key auto_increment,
                    name varchar (255) not null ,
                    species varchar(255),
                    owner smallint,
                    foreign key (owner) references owner(owner_id)
);

create table visit(
                      visit_id smallint primary key auto_increment,
                      visit_date date,
                      diagnosis varchar (255),
                      fee decimal(10,2) check (fee >= 0),
                      owner_id smallint,
                      foreign key (owner_id) references owner(owner_id)
);

insert into owner (name, phonenumber) values ('Anna Berg', 07071111111);
insert into owner (name, phonenumber) values ('Erik Holm', 07022222222);
insert into owner (name, phonenumber) values ('Sara Lind', 07033333333);
insert into owner (name, phonenumber) VALUES ('jonatan Åström', 0704444444);

insert into pet (name, species,owner) VALUES ('Rex','Hund',1);
insert into pet (name, species,owner) VALUES ('Misse','Katt',1);
insert into pet (name, species,owner) VALUES ('Bella','Hund',2);
insert into pet (name, species,owner) VALUES ('Pelle','Kanin',3);
insert into pet (name, species,owner) VALUES ('Katla','Drake',4);

insert into visit (visit_date, diagnosis, fee, owner_id)
    values
    ('2026-01-10','Vaccination', 450.00,1),
    ('2026-03-02','Klokklippning', 150.00, 1 ),
    ('2026-02-14','Öroninflamation', 600.00, 1),
    ('2026-01-20', 'Hälta', 800.00,2),
    ('2026-04-05', 'Kontroll',300.00,2),
    ('2026-02-28 ','Tandkontroll',350.00,3),
    ('2026-12-01','Halsbränna', 250.00, 4);

select count(*) from owner;
select count(*) from pet;
select count(*) from visit;

insert into pet (name, species, owner) value ('Kråkan', 'Kråka', 5);

insert into visit (visit_date, diagnosis, fee, owner_id) values
        ('2026-01-10','Vaccination', -1.00,1);