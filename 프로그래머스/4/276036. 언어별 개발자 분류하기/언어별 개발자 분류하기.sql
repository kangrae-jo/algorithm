select 
    case
        when MAX(s.NAME = 'Python') = 1
            AND MAX(s.CATEGORY = 'Front End') = 1 THEN 'A'
        when MAX(s.NAME = 'C#') = 1 then 'B'
        when MAX(s.CATEGORY = 'Front End') = 1 then 'C' 
    end as GRADE,
    d.ID as ID,
    d.EMAIL as EMAIL
from DEVELOPERS as d
inner join SKILLCODES as s
    on d.SKILL_CODE&s.CODE = s.CODE
group by d.ID, d.EMAIL
having GRADE is not null
order by GRADE asc, d.ID asc;
