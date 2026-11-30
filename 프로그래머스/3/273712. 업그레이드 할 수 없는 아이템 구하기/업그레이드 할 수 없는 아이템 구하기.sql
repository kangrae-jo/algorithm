select i.ITEM_ID, i.ITEM_NAME, i.RARITY
from ITEM_INFO as i
where not exists (
    select 1
    from ITEM_TREE as t
    where i.ITEM_ID = t.PARENT_ITEM_ID
)
order by i.ITEM_ID desc;