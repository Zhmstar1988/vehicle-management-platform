CREATE TABLE IF NOT EXISTS undo_log (
    id            bigint(20)      NOT NULL AUTO_INCREMENT,
    ranch_id     bigint(20)      NOT NULL,
    xid           varchar(128)    NOT NULL,
    context       varchar(128)    NOT NULL,
    ollback_info longblob        NOT NULL,
    log_status    int(11)         NOT NULL,
    log_created   datetime        NOT NULL,
    log_modified  datetime        NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY ux_branch_id (ranch_id),
    KEY idx_xid (xid)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Seata AT undo_log';