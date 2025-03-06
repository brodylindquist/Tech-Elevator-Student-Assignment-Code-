DROP TABLE IF EXISTS member cascade;
DROP TABLE IF EXISTS event cascade;
DROP TABLE IF EXISTS interest_group cascade;
DROP TABLE IF EXISTS group_member;
DROP TABLE IF EXISTS event_member;


CREATE TABLE member (

    id_number serial NOT NULL,
    first_name varchar(50) NOT NULL,    -- as much as I would prefer first and last name to be combined, the readme has them
    last_name varchar(50) NOT NULL,     -- on separate lines so I assume that is not what it wants
    email varchar(80) NOT NULL,
    phone_number varchar(15),           -- using varchar instead of int to allow for dashes
    date_of_birth date NOT NULL,
    reminders bool NOT NULL DEFAULT true,

    CONSTRAINT PK_member PRIMARY KEY (id_number)
);

CREATE TABLE interest_group (

    id serial NOT NULL,
    name varchar(100) NOT NULL UNIQUE,              -- The group name is unique and could be used as a primary key, but the assignment requires a separate id for some reason

    CONSTRAINT PK_interest_group PRIMARY KEY (id)
);

CREATE TABLE event (

    number serial NOT NULL,
    name varchar(50) NOT NULL,
    description varchar(250) NOT NULL,
    start_date date DEFAULT now(),
	start_time time DEFAULT now(),
    duration time CHECK (duration >= '00:30:00'),
    lead_group varchar(100),

    CONSTRAINT PK_event PRIMARY KEY (number)
);

CREATE TABLE group_member (

    member_id int NOT NULL,
    group_id int NOT NULL,

    CONSTRAINT FK_member_id FOREIGN KEY (member_id) REFERENCES member(id_number),
    CONSTRAINT FK_group_id FOREIGN KEY (group_id) REFERENCES interest_group(id)
);

CREATE TABLE event_member (

    event_id int NOT NULL,
    member_id int NOT NULL,

    CONSTRAINT FK_event_id FOREIGN KEY (event_id) REFERENCES event(number),
    CONSTRAINT FK_member_id FOREIGN KEY (member_id) REFERENCES member(id_number)
);

-- I hope you're ready because I'm not about to spend an hour typing out random names only for them to be boring

INSERT INTO member (first_name, last_name, email, phone_number, date_of_birth, reminders) VALUES
    ('Brody', 'Lindquist', 'brodylindquist@gmail.com', '801-628-6299', '2005-05-16', true),
    ('Person', 'Two', 'person2@genericdomain.org', '1234567890', '2000-01-01', default),
    ('Oombago', 'Tallahee', 'forgashundra@ritwanko.com', null, '1968-07-18', true),
    ('Lucifer', 'Morningstar', 'bigboss@hell.gov', '666', '6666-06-06', false),
    ('John', 'Doe', 'johndoe@gmail.com', '801-686-2371', '2025-03-04', default),
    ('Jane', 'Doe', 'janedoe@gmail.com', '801-686-2372', '2025-03-04', default),
    ('THE', 'CUBE', 'THECUBE@THECUBE.CUBE', '+1-843-2823', '9999-12-31', true),
    ('THE', 'SPHERE', 'THESPHERE@THESPHERE.SPHERE', '+1-843-774373', '1000-01-01', false);

INSERT INTO interest_group (name) VALUES
    ('Book Club'),
    ('Society for the Preservation of the Extant Members of the Lavender-Bellied Screaming Toad Genus'),
    ('Extraplanar Baking Enthusiasts');

INSERT INTO event (name, description, start_date, start_time, duration, lead_group) VALUES
    ('Book Club weekly meeting', 'This week''s book is "Wind and Truth"', '2025-03-04', '15:00:00', '01:00:00', 'Book Club'),
    ('Preservation experiment #782', 'Attempting preservation for long-term storage using newly acquired "resource"', '2025-03-04', '08:00:00', '02:00:00', 'Society for the Preservation of the Extant Members of the Lavender-Bellied Screaming Toad Genus'),
    ('Introduction to Flambergian Hypercrykatisses', 'We will be using a new ingredient this epoch, don''t miss it!', '2026-08-28', '01:48:59', '23:59:59', 'Extraplanar Baking Enthusiasts'),
    ('Book Club Fire Sale', 'One of our members has sadly passed away, and we are putting his old stuff up for sale!', '2025-03-04', '10:00:10', '10:00:00', 'Book Club');

INSERT INTO group_member (group_id, member_id) VALUES
    ((SELECT id FROM interest_group WHERE name = 'Book Club' LIMIT 1),
     (SELECT id_number FROM member WHERE first_name = 'Brody' LIMIT 1)),
    ((SELECT id FROM interest_group WHERE name = 'Book Club' LIMIT 1),
     (SELECT id_number FROM member WHERE first_name = 'John' LIMIT 1)),
    ((SELECT id FROM interest_group WHERE name = 'Book Club' LIMIT 1),
     (SELECT id_number FROM member WHERE first_name = 'Jane' LIMIT 1)),
    ((SELECT id FROM interest_group WHERE name = 'Book Club' LIMIT 1),
     (SELECT id_number FROM member WHERE first_name = 'Person' LIMIT 1)),

    ((SELECT id FROM interest_group WHERE name = 'Society for the Preservation of the Extant Members of the Lavender-Bellied Screaming Toad Genus' LIMIT 1),
     (SELECT id_number FROM member WHERE first_name = 'Oombago' LIMIT 1)),
    ((SELECT id FROM interest_group WHERE name = 'Society for the Preservation of the Extant Members of the Lavender-Bellied Screaming Toad Genus' LIMIT 1),
     (SELECT id_number FROM member WHERE first_name = 'Person' LIMIT 1)),

    ((SELECT id FROM interest_group WHERE name = 'Extraplanar Baking Enthusiasts' LIMIT 1),
    (SELECT id_number FROM member WHERE last_name = 'CUBE' LIMIT 1)),                                -- unintentional, but this is exactly why I would have preferred to combine first and last name
    ((SELECT id FROM interest_group WHERE name = 'Extraplanar Baking Enthusiasts' LIMIT 1),
    (SELECT id_number FROM member WHERE last_name = 'SPHERE' LIMIT 1));



INSERT INTO event_member (event_id, member_id) VALUES
    ((SELECT number FROM event WHERE name = 'Book Club weekly meeting' LIMIT 1),
    (SELECT id_number FROM member WHERE first_name = 'Brody')),
    ((SELECT number FROM event WHERE name = 'Book Club weekly meeting' LIMIT 1),
    (SELECT id_number FROM member WHERE first_name = 'John')),
    ((SELECT number FROM event WHERE name = 'Book Club weekly meeting' LIMIT 1),
    (SELECT id_number FROM member WHERE first_name = 'Jane')),
    ((SELECT number FROM event WHERE name = 'Book Club weekly meeting' LIMIT 1),
    (SELECT id_number FROM member WHERE first_name = 'Person')),

    ((SELECT number FROM event WHERE name = 'Preservation experiment #782' LIMIT 1),
    (SELECT id_number FROM member WHERE first_name = 'Oombago')),
    ((SELECT number FROM event WHERE name = 'Preservation experiment #782' LIMIT 1),
    (SELECT id_number FROM member WHERE first_name = 'John')),

    ((SELECT number FROM event WHERE name = 'Introduction to Flambergian Hypercrykatisses' LIMIT 1),
    (SELECT id_number FROM member WHERE last_name = 'CUBE')),
    ((SELECT number FROM event WHERE name = 'Introduction to Flambergian Hypercrykatisses' LIMIT 1),
    (SELECT id_number FROM member WHERE last_name = 'SPHERE')),
    ((SELECT number FROM event WHERE name = 'Introduction to Flambergian Hypercrykatisses' LIMIT 1),
    (SELECT id_number FROM member WHERE first_name = 'Lucifer')),
    ((SELECT number FROM event WHERE name = 'Introduction to Flambergian Hypercrykatisses' LIMIT 1),
    (SELECT id_number FROM member WHERE first_name = 'Oombago')),

    ((SELECT number FROM event WHERE name = 'Book Club Fire Sale' LIMIT 1),
    (SELECT id_number FROM member WHERE first_name = 'Brody')),
    ((SELECT number FROM event WHERE name = 'Book Club Fire Sale' LIMIT 1),
    (SELECT id_number FROM member WHERE first_name = 'Jane')),
    ((SELECT number FROM event WHERE name = 'Book Club Fire Sale' LIMIT 1),
    (SELECT id_number FROM member WHERE first_name = 'Person'));