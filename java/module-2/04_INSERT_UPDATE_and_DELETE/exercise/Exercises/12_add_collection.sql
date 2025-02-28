-- 12. Write an INSERT query to create a "Bill Murray Collection" in the collection table. For the movies that have Bill Murray in them,
--     write an UPDATE query to set their collection ID to the "Bill Murray Collection". (1 row, 6 rows)

INSERT INTO collection(collection_name)
VALUES ('Bill Murray Collection');

UPDATE movie
SET collection_id = (SELECT collection_id FROM collection WHERE collection_name = 'Bill Murray Collection')
WHERE movie_id IN (                                                         --check if movie_id is in list of bill's movies
    SELECT movie_id FROM movie_actor WHERE actor_id = (                     --return bill's movies from bill's actor_id
        SELECT person_id FROM person WHERE person_name = 'Bill Murray'      --return bill's actor/person_id from his name
        )
);