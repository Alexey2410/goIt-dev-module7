SELECT id, MOD(DATEDIFF('MONTH', start_date, finish_date), 12) AS duration_months
FROM project
where MOD(DATEDIFF('MONTH', start_date, finish_date), 12) = (SELECT max(MOD(DATEDIFF('MONTH', start_date, finish_date), 12))
                                                          FROM project);