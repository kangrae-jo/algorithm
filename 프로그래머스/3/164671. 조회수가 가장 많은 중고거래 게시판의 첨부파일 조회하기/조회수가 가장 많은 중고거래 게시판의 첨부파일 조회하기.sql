select concat('/home/grep/src/', f.BOARD_ID, '/', f.FILE_ID, f.FILE_NAME, f.FILE_EXT) AS FILE_PATH
from USED_GOODS_FILE as f
where f.board_id = (
    select b.board_id
    from USED_GOODS_BOARD as b
    order by b.views desc
    limit 1
) 
order by f.file_id desc;
