-- 11. Hollywood is remaking the classic movie "The Blob" and doesn't have a director yet. Write an INSERT query to add yourself to the person
--     table, and an UPDATE query to assign yourself as the director of "The Blob" (the movie is already in the movie table). (1 record each)

INSERT INTO person (person_name) VALUES ('A. Student');
UPDATE movie
    SET director_id = (
        SELECT person_id
            FROM person
            WHERE person_name = 'A. Student'
        )
    WHERE title = 'The Blob';
