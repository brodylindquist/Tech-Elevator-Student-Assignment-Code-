DROP TABLE IF EXISTS person CASCADE;
CREATE TABLE person (
	id serial NOT null,
	name varchar(50),
	address varchar(100),
	phone_number varchar(10),
	CONSTRAINT pk_person PRIMARY KEY(id)
);

DROP TABLE IF EXISTS art CASCADE;
CREATE TABLE art (
	id serial NOT null,
	artist_id int,
	CONSTRAINT pk_art PRIMARY KEY (id),
	CONSTRAINT fk_artist_id FOREIGN KEY (artist_id) REFERENCES person(id)
);

DROP TABLE IF EXISTS sale CASCADE;
CREATE TABLE sale (
	id serial NOT null,
	date date DEFAULT now(),
	price int,
	art_id int,
	customer_id int,
	CONSTRAINT pk_sale PRIMARY KEY (id),
	CONSTRAINT fk_art_id FOREIGN KEY (art_id) REFERENCES art(id),
	CONSTRAINT fk_customer_id FOREIGN KEY (customer_id) REFERENCES person(id)
);