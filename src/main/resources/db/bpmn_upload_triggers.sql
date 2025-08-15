DROP TRIGGER IF EXISTS trg_bpmn_upload_insert;
DELIMITER $$
CREATE TRIGGER trg_bpmn_upload_insert
AFTER INSERT ON bpmn_upload
FOR EACH ROW
BEGIN
    INSERT INTO bpmn_upload_history (
        bpmn_upload_id,
        version,
        name,
        process_key,
        path,
        path_svg,
        is_published,
        is_deployed,
        organization_id,
        created_by,
        created_date,
        last_modified_by,
        last_modified_date
    )
    VALUES (
        NEW.id,
        NEW.version,
        NEW.name,
        NEW.process_key,
        NEW.path,
        NEW.path_svg,
        NEW.is_published,
        NEW.is_deployed,
        NEW.organization_id,
        NEW.created_by,
        NEW.created_date,
        NEW.last_modified_by,
        NEW.last_modified_date
    );
END$$
DELIMITER ;

DROP TRIGGER IF EXISTS trg_bpmn_upload_update;
DELIMITER $$
CREATE TRIGGER trg_bpmn_upload_update
AFTER UPDATE ON bpmn_upload
FOR EACH ROW
BEGIN
    INSERT INTO bpmn_upload_history (
        bpmn_upload_id,
        version,
        name,
        process_key,
        path,
        path_svg,
        is_published,
        is_deployed,
        organization_id,
        created_by,
        created_date,
        last_modified_by,
        last_modified_date
    )
    VALUES (
        NEW.id,
        NEW.version,
        NEW.name,
        NEW.process_key,
        NEW.path,
        NEW.path_svg,
        NEW.is_published,
        NEW.is_deployed,
        NEW.organization_id,
        NEW.created_by,
        NEW.created_date,
        NEW.last_modified_by,
        NEW.last_modified_date
    );
END$$
DELIMITER ;

DROP TRIGGER IF EXISTS trg_bpmn_upload_delete;
DELIMITER $$
CREATE TRIGGER trg_bpmn_upload_delete
AFTER DELETE ON bpmn_upload
FOR EACH ROW
BEGIN
    INSERT INTO bpmn_upload_history (
        bpmn_upload_id,
        version,
        name,
        process_key,
        path,
        path_svg,
        is_published,
        is_deployed,
        organization_id,
        created_by,
        created_date,
        last_modified_by,
        last_modified_date
    )
    VALUES (
        OLD.id,
        OLD.version,
        OLD.name,
        OLD.process_key,
        OLD.path,
        OLD.path_svg,
        OLD.is_published,
        OLD.is_deployed,
        OLD.organization_id,
        OLD.created_by,
        OLD.created_date,
        OLD.last_modified_by,
        OLD.last_modified_date
    );
END$$
DELIMITER ; 