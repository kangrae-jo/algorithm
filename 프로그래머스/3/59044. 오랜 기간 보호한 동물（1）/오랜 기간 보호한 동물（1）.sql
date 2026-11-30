select ins.NAME, ins.DATETIME
from ANIMAL_INS as ins
where not exists (
    select 1
    from ANIMAL_OUTS as outs
    where outs.ANIMAL_ID = ins.ANIMAL_ID
)
order by ins.DATETIME asc
limit 3;