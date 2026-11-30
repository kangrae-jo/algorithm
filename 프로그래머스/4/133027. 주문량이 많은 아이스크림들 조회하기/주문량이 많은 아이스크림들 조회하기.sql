select f.FLAVOR
from FIRST_HALF as f
join (
    select FLAVOR, sum(TOTAL_ORDER) as JULY_TOTAL 
    from JULY
    group by FLAVOR
) as j on j.FLAVOR = f.FLAVOR
order by f.TOTAL_ORDER + j.JULY_TOTAL desc
limit 3;