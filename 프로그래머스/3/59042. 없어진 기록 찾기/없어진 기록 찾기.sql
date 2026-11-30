select 
    outs.ANIMAL_ID,
    outs.NAME
from ANIMAL_INS as ins
right join ANIMAL_OUTS as outs
    on ins.ANIMAL_ID = outs.ANIMAL_ID
where ins.ANIMAL_ID is null
order by ins.ANIMAL_ID asc;