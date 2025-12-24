INSERT INTO intern_role_history (id, start_time, end_time, is_deleted,
                                 created_at, updated_at, intern_id, intern_role_id)
VALUES (:id, :startTime, :endTime, :isDeleted,
        :createdAt, :updatedAt, :internId, :internRoleId);