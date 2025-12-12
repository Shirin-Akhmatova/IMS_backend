package kg.nurtelecom.qa.ims.dto.request;

public class LessonRequestDto {

    private String name;

    public LessonRequestDto() {}

    public LessonRequestDto(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
