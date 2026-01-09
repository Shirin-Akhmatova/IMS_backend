UPDATE making_phone_calls
SET call_count = :call_count,
    note = :note,
    updated_at = :updated_at,
    candidate_id = :candidate_id,
    selection_test_id = :selection_test_id,
    call_status_id = :call_status_id
WHERE id =:id
  AND is_deleted = FALSE;