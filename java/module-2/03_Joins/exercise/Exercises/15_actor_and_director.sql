-- 15. The title of the movie and the name of director for movies where the director was also an actor in the same movie.
-- Order the results by movie title (A-Z)
-- (73 rows)

SELECT m.title, pd.person_name FROM movie m
JOIN person pd ON m.director_id = pd.person_id
JOIN movie_actor ma ON ma.movie_id = m.movie_id
JOIN person pa ON pa.person_id = ma.actor_id
WHERE pd.person_name = pa.person_name
ORDER BY m.title;