package kg.nurtelecom.qa.ims.dto.request;

public class DateOfTheWeekRequestDto {

    private String name;

    public DateOfTheWeekRequestDto() {}

    public DateOfTheWeekRequestDto(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}