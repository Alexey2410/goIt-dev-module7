select p.id as projectId, MOD(DATEDIFF('MONTH', start_date, finish_date), 12)*SUM(w.salary) as price  from project_worker pw, project p, worker w
where pw.project_id = p.id
  and pw.worker_id= w.id
group by p.id
order by price desc;