package kz.uib.moodleapi.entity;

import java.time.OffsetDateTime;

public class Teacher {
    private Long id;
    private Long departmentId;
    private Long userId;
    private Double salary;
    private Boolean isFullTime;
    private String degree;
    private OffsetDateTime studyingStartedTime;

    public Teacher() {
    }

    public Teacher(Long id, Long departmentId, Long userId, Double salary, Boolean isFullTime, String degree, OffsetDateTime studyingStartedTime) {
        this.id = id;
        this.departmentId = departmentId;
        this.userId = userId;
        this.salary = salary;
        this.isFullTime = isFullTime;
        this.degree = degree;
        this.studyingStartedTime = studyingStartedTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public Boolean getIsFullTime() {
        return isFullTime;
    }

    public void setIsFullTime(Boolean isFullTime) {
        this.isFullTime = isFullTime;
    }

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }

    public OffsetDateTime getStudyingStartedTime() {
        return studyingStartedTime;
    }

    public void setStudyingStartedTime(OffsetDateTime studyingStartedTime) {
        this.studyingStartedTime = studyingStartedTime;
    }
}
