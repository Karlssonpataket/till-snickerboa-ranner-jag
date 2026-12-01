# Inlämningsuppgift 2 

## Del A
### 1.
I denna tabellen upprepas ägarens telefonnummer flera gånger. Det hade varit bättre att
lagra kundinformationen i en separat tabell och sedan koppla ihop den med en foreign key i tabellen vi ser ex. Owner_id.
På detta sätt behöver vi bara uppdatera informationen på ett ställe och därmed hindrar vi att vi missar något ställe om
vi skulle behöva ändra informationen. Som det ser ut nu blir det väldigt bökigt att ändra någons telefonnummer och risken
är stor att vi missar något ställe så att det finns kvar ett gammalt telefonnummer någonstans i databasen.

### 2.
create table owner(
owner_id smallint primary key auto_increment,
name varchar(255),
phonenumber varchar(255)
);

create table pet(
pet_id smallint primary key auto_increment,
name varchar (255),
species varchar(255),
owner smallint,
foreign key (owner) references owner(owner_id)
);

create table visit(
visit_id smallint primary key auto_increment,
visit_date date,
diagnosis varchar (255),
fee decimal(10,2),
owner_id smallint,
foreign key (owner_id) references owner(owner_id)
);


### 3.
select count(*) from owner; = 4
select count(*) from pet; = 5
select count(*) from visit; = 7

Den räknar med mig och mitt fiktiva husdjur och ett fiktivt besök.

## Del B

### 4.
lagt till ändringar i kode.

### 5.
Jag försökte lägga till en pet med owner_id 5 som inte finns.
[23000][1452] Cannot add or update a child row: a foreign key constraint fails
(`vetclinic`.`Pet`, CONSTRAINT `pet_ibfk_1` FOREIGN KEY (`owner`) REFERENCES `owner` (`owner_id`))

Jag försökte lägga till ettbesök med -1.00 i fee.
[HY000][3819] Check constraint 'visit_chk_1' is violated.

### 6.



