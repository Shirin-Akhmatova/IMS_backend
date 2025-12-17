package kg.nurtelecom.qa.ims.dto.request;

import java.time.LocalDate;

public class CurriculumUpdateRequest {
    private LocalDate date;
    private String note;
    private Long typeOfLessonId;
    private Long dayOfTheWeekId;
    private Long departmentId;
    private Long lessonsTopicId;
    private Long teacherId;

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }

    public Long getTypeOfLessonId() { return typeOfLessonId; }
    public void setTypeOfLessonId(Long typeOfLessonId) { this.typeOfLessonId = typeOfLessonId; }

    public Long getDayOfTheWeekId() { return dayOfTheWeekId; }
    public void setDayOfTheWeekId(Long dayOfTheWeekId) { this.dayOfTheWeekId = dayOfTheWeekId; }

    public Long getDepartmentId() { return departmentId; }
    public void setDepartmentId(Long departmentId) { this.departmentId = departmentId; }


    public Long getLessonsTopicId() { return lessonsTopicId; }
    public void setLessonsTopicId(Long lessonsTopicId) { this.lessonsTopicId = lessonsTopicId; }

    public Long getTeacherId() { return teacherId; }
    public void setTeacherId(Long teacherId) { this.teacherId = teacherId; }
}
