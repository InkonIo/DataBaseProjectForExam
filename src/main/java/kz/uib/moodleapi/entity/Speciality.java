package kz.uib.moodleapi.entity;

import java.time.OffsetDateTime;

public class Speciality {
    private Long id;
    private String code;
    private String name;
    private Long departmentId;
    private OffsetDateTime createdTime;
    private OffsetDateTime updatedTime;

    public Speciality() {
    }

    public Speciality(Long id, String code, String name, Long departmentId, OffsetDateTime createdTime, OffsetDateTime updatedTime) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.departmentId = departmentId;
        this.createdTime = createdTime;
        this.updatedTime = updatedTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public OffsetDateTime getCreatedTime() {
        return createdTime;
    }

    public void setCreatedTime(OffsetDateTime createdTime) {
        this.createdTime = createdTime;
    }

    public OffsetDateTime getUpdatedTime() {
        return updatedTime;
    }

    public void setUpdatedTime(OffsetDateTime updatedTime) {
        this.updatedTime = updatedTime;
    }
}
