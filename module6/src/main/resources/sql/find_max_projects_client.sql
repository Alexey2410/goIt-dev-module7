select c.name, countClient.projectcount from (select project.client_id as clientId, count(project.id) as projectCount from client, project
                                              where client.id = project.client_id
                                              group by project.client_id) as countClient, client c
where countClient.clientid = c.id and
    countClient.projectcount = (select max(cnt)
                                from (
                                         select count(*) as cnt
                                         from project
                                         group by client_id
                                     ))
;