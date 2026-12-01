select o.ANIMAL_ID, o.ANIMAL_TYPE, o.NAME
from ANIMAL_INS as i
inner join ANIMAL_OUTS as o
    on i.ANIMAL_ID = o.ANIMAL_ID
    and (i.SEX_UPON_INTAKE = 'Intact Male' or i.SEX_UPON_INTAKE = 'Intact Female')
    and (o.SEX_UPON_OUTCOME = 'Spayed Female' or o.SEX_UPON_OUTCOME = 'Neutered Male')
order by o.ANIMAL_ID asc;