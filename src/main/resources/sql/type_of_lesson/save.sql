INSERT INTO type_of_lessons (
    id,
    lesson_name,
    is_deleted,
    created_at,
    updated_at
) VALUES (
             :id,
             :lessonName,
             :isDeleted,
             :createdAt,
             :updatedAt
         );