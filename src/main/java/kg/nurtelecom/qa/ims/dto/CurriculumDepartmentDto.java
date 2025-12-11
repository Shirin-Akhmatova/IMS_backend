package kg.nurtelecom.qa.ims.dto;

import kg.nurtelecom.qa.ims.model.CurriculumDepartment;

public class CurriculumDepartmentDto {
    private Long id;
    private String cdName;

    public CurriculumDepartmentDto() {}

    public CurriculumDepartmentDto(CurriculumDepartment dept) {
        this.id = dept.getId();
        this.cdName = dept.getCdName();
    }

    public String getCdName() { return cdName; }
    public void setCdName(String cdName) { this.cdName = cdName; }

    public CurriculumDepartment toEntity() {
        CurriculumDepartment entity = new CurriculumDepartment();
        entity.setId(this.id);
        entity.setCdName(this.cdName);
        entity.setDeleted(false);
        return entity;
    }
}
