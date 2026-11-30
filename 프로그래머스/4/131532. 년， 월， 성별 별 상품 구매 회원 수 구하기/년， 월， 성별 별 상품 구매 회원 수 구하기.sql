select 
    year(o.SALES_DATE) as YEAR,
    month(o.SALES_DATE) as MONTH,
    u.GENDER as GENDER,
    count(distinct u.USER_ID)as USERS
from USER_INFO as u
inner join ONLINE_SALE as o
    on u.USER_ID = o.USER_ID
group by year(o.SALES_DATE), month(o.SALES_DATE), u.GENDER
having u.GENDER is not null
order by YEAR asc, MONTH asc, GENDER asc;
