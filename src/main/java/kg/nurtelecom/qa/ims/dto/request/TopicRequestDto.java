package kg.nurtelecom.qa.ims.dto.request;

public class TopicRequestDto {

    private String name;

    public TopicRequestDto() {}

    public TopicRequestDto(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}