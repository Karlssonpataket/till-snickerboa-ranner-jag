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


