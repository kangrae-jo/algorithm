select 
    count(f.ID) as FISH_COUNT, 
    max(f.LENGTH) as MAX_LENGTH,
    f.FISH_TYPE
from FISH_INFO as f
group by f.FISH_TYPE
having avg(ifnull(LENGTH, 10)) >= 33
order by f.FISH_TYPE asc
