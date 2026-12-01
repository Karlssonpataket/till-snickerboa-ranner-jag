# Inlämningsuppgift 2 

## Del A
### 1.
I denna tabellen upprepas ägarens telefonnummer flera gånger. Det hade varit bättre att
lagra kundinformationen i en separat tabell och sedan koppla ihop den med en foreign key i tabellen vi ser ex. Owner_id.
På detta sätt behöver vi bara uppdatera informationen på ett ställe och därmed hindrar vi att vi missar något ställe om
vi skulle behöva ändra informationen. Som det ser ut nu blir det väldigt bökigt att ändra någons telefonnummer och risken
är stor att vi missar något ställe så att det finns kvar ett gammalt telefonnummer någonstans i databasen.

### 2.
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

### 3.

