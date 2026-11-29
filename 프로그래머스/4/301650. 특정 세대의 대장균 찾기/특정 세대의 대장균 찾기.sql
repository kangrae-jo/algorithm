select c.ID from ECOLI_DATA as gp
inner join ECOLI_DATA as p
    on gp.ID = p.PARENT_ID
inner join ECOLI_DATA as c
    on p.ID = c.PARENT_ID
where gp.PARENT_ID is null
order by ID asc;
