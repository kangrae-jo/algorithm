select child.ITEM_ID, child.ITEM_NAME, child.RARITY from ITEM_TREE as tree
inner join ITEM_INFO as parent
    on tree.PARENT_ITEM_ID = parent.ITEM_ID
inner join ITEM_INFO as child
    on tree.ITEM_ID = child.ITEM_ID
where parent.RARITY = 'RARE'
order by child.ITEM_ID desc;