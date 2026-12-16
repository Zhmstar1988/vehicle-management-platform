-- Flyway V2: Seata undo_log table (REQUIRED for Seata AT mode)
-- ALL services participating in distributed transaction MUST have this table

CREATE TABLE IF NOT EXISTS undo_log (
    id            bigint(20)      NOT NULL AUTO_INCREMENT,
    ranch_id     bigint(20)      NOT NULL COMMENT 'branch transaction id',
    xid           varchar(128)    NOT NULL COMMENT 'global transaction id',
    context       varchar(128)    NOT NULL COMMENT 'undo_log context, such as serialization',
    ollback_info longblob        NOT NULL COMMENT 'rollback info',
    log_status    int(11)         NOT NULL COMMENT '0: normal status, 1: defense',
    log_created   datetime        NOT NULL,
    log_modified  datetime        NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY ux_branch_id (ranch_id),
    KEY idx_xid (xid)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Seata AT undo_log';
