package kg.nurtelecom.qa.ims.model;

import java.time.LocalDateTime;
import kg.nurtelecom.qa.ims.model.Department;

public class Candidate {
    private Long id;
    private String surname;
    private String name;
    private String patronymic;
    private int age;
    private String phone_number;
    private String login_telegram;
    private String email;
    private String city;
    private String citizenship;
    private boolean isStudent;
    private String university;
    private String specialization;
    private String itExperience;
    private String placeOfWork;
    private String internInformation;
    private String reasonOfChoice;
    private String findOutAbout;
    private String knowledgeOfLanguages;
    private String githubUrl;
    private String itExpDepartment;
    private boolean isDeleted;
    private LocalDateTime createAt;
    private LocalDateTime updatedAt;
    private Long departmentId;

    public Candidate(Long id, String surname, String name, String patronymic, int age, String phone_number, String login_telegram, String email, String city, String citizenship, boolean isStudent, String university, String specialization, String itExperience, String placeOfWork, String internInformation, String reasonOfChoice, String findOutAbout, String knowledgeOfLanguages, String githubUrl, String itExpDepartment, boolean isDeleted, LocalDateTime createAt, LocalDateTime updatedAt, Long departmentId) {
        this.id = id;
        this.surname = surname;
        this.name = name;
        this.patronymic = patronymic;
        this.age = age;
        this.phone_number = phone_number;
        this.login_telegram = login_telegram;
        this.email = email;
        this.city = city;
        this.citizenship = citizenship;
        this.isStudent = isStudent;
        this.university = university;
        this.specialization = specialization;
        this.itExperience = itExperience;
        this.placeOfWork = placeOfWork;
        this.internInformation = internInformation;
        this.reasonOfChoice = reasonOfChoice;
        this.findOutAbout = findOutAbout;
        this.knowledgeOfLanguages = knowledgeOfLanguages;
        this.githubUrl = githubUrl;
        this.itExpDepartment = itExpDepartment;
        this.isDeleted = isDeleted;
        this.createAt = createAt;
        this.updatedAt = updatedAt;
        this.departmentId = departmentId;
    }

    public Candidate() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPatronymic() {
        return patronymic;
    }

    public void setPatronymic(String patronymic) {
        this.patronymic = patronymic;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPhone_number() {
        return phone_number;
    }

    public void setPhone_number(String phone_number) {
        this.phone_number = phone_number;
    }

    public String getLogin_telegram() {
        return login_telegram;
    }

    public void setLogin_telegram(String login_telegram) {
        this.login_telegram = login_telegram;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCitizenship() {
        return citizenship;
    }

    public void setCitizenship(String citizenship) {
        this.citizenship = citizenship;
    }

    public boolean isStudent() {
        return isStudent;
    }

    public void setStudent(boolean student) {
        isStudent = student;
    }

    public String getUniversity() {
        return university;
    }

    public void setUniversity(String university) {
        this.university = university;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getItExperience() {
        return itExperience;
    }

    public void setItExperience(String itExperience) {
        this.itExperience = itExperience;
    }

    public String getPlaceOfWork() {
        return placeOfWork;
    }

    public void setPlaceOfWork(String placeOfWork) {
        this.placeOfWork = placeOfWork;
    }

    public String getInternInformation() {
        return internInformation;
    }

    public void setInternInformation(String internInformation) {
        this.internInformation = internInformation;
    }

    public String getReasonOfChoice() {
        return reasonOfChoice;
    }

    public void setReasonOfChoice(String reasonOfChoice) {
        this.reasonOfChoice = reasonOfChoice;
    }

    public String getFindOutAbout() {
        return findOutAbout;
    }

    public void setFindOutAbout(String findOutAbout) {
        this.findOutAbout = findOutAbout;
    }

    public String getKnowledgeOfLanguages() {
        return knowledgeOfLanguages;
    }

    public void setKnowledgeOfLanguages(String knowledgeOfLanguages) {
        this.knowledgeOfLanguages = knowledgeOfLanguages;
    }

    public String getGithubUrl() {
        return githubUrl;
    }

    public void setGithubUrl(String githubUrl) {
        this.githubUrl = githubUrl;
    }

    public String getItExpDepartment() {
        return itExpDepartment;
    }

    public void setItExpDepartment(String itExpDepartment) {
        this.itExpDepartment = itExpDepartment;
    }

    public boolean isDeleted() {
        return isDeleted;
    }

    public void setDeleted(boolean deleted) {
        isDeleted = deleted;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public void setCreateAt(LocalDateTime createAt) {
        this.createAt = createAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }
}
