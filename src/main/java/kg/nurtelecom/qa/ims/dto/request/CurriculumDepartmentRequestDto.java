package kg.nurtelecom.qa.ims.dto.request;

public class CurriculumDepartmentRequestDto {

    private String cdName;

    public CurriculumDepartmentRequestDto() {}

    public CurriculumDepartmentRequestDto(String cdName) {
        this.cdName = cdName;
    }

    public String getCdName() {
        return cdName;
    }

    public void setCdName(String cdName) {
        this.cdName = cdName;
    }
}