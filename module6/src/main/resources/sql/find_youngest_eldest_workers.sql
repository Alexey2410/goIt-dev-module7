select 'YOUNGEST' as type, birthday from worker where birthday = (
    select max(birthday) from worker)
union all
select 'ELDEST' as type, birthday from worker where birthday = (
    select min(birthday) from worker);