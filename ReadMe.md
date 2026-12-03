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
start transaction;
insert into owner (name, phonenumber) values('Stefan Håkansson',0705555555);
update pet set owner = 5 where pet_id = 1;
select * from pet where pet_id = 1;

commit;

## Del C
### 7.

SQL från JDBC: select pet_id, name, species, owner from pet limit 10.

SQL från JPA: select p1_0.pet_id, p1_0.name, p1_0.owner, p1_0.species from pet p1_0 limit ?

Egentligen ser SQL:en nästan likadan ut om man jämför dem. Enda skillnaden är väl att JPA använder en alias p1_0 framför 
varje kolumnnamn och att limiten som jag satte mest för att öva mig på att få in det i mitt tankesätt inte visas vid utskrift
utan ersätts med ?. Sen kan jag också notera att ordningen har ändrats lite i JPA, owner står före species. Men listan kommer ut 
som jag vill ha den i konsolen med ägar_id sist. Om jag förstår det rätt verkar det som att alla icke primärnycklar hamnar
i bokstavsordning och det verkar ju stämma i det här fallet.



