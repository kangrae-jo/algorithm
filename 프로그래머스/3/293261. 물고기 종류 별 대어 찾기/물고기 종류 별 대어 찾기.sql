select i.ID, n.FISH_NAME, i.LENGTH
from FISH_INFO as i
inner join FISH_NAME_INFO as n
    on i.FISH_TYPE = n.FISH_TYPE
where (i.FISH_TYPE, i.LENGTH) in (
    select FISH_TYPE, MAX(LENGTH) as MAX_LENGTH
    from FISH_INFO as f
    group by FISH_TYPE
)
order by i.ID asc;