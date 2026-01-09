INSERT INTO making_phone_calls (call_count,
                               note,
                               is_deleted,
                               created_at,
                               updated_at,
                               candidate_id,
                               selection_test_id,
                               call_status_id)
VALUES (:call_count,
       :note,
       FALSE,
       :created_at,
       :updated_at,
       :candidate_id,
       :selection_test_id,
       :call_status_id)
RETURNING id;
