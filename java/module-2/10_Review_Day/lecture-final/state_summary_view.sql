DROP VIEW IF EXISTS state_summary;

CREATE VIEW state_summary
AS
SELECT
	s.state_abbreviation,
	COALESCE(AVG(s.population)::NUMERIC(12,0),0) as avg_st_pop,
	COALESCE(AVG(c.population)::NUMERIC(12,0),0) as avg_cty_pop,
	COUNT(DISTINCT(c.city_id)) as cty_basis_cnt,
	COALESCE(AVG(p.area)::NUMERIC(12,2),0) as avg_park_area,
	COUNT(DISTINCT(p.park_id)) as park_basis_cnt
FROM
	state s
		LEFT OUTER JOIN  city c
			ON c.state_abbreviation = s.state_abbreviation
		LEFT OUTER JOIN park_state ps
			ON ps.state_abbreviation = s.state_abbreviation
			LEFT OUTER JOIN park p
				ON p.park_id = ps.park_id
GROUP BY s.state_abbreviation
;

--SELECT * FROM state_summary WHERE state_abbreviation = 'CA';