
select p.ID, count(c.ID) from ECOLI_DATA as p
left join ECOLI_DATA as c
    on c.PARENT_ID = p.ID
group by p.ID
order by p.ID asc