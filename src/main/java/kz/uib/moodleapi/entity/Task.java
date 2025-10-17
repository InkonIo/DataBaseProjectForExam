package kz.uib.moodleapi.entity;

import java.time.OffsetDateTime;

public class Task {
    private Long id;
    private Long courseId;

    private String type;
    private String title;
    private String description;
    private byte[] file;
    private OffsetDateTime startedTime;
    private OffsetDateTime expiredTime;
    private OffsetDateTime createdTime;
    private OffsetDateTime updatedTime;

    public Task() {
    }

    public Task(Long id, Long courseId, String type, String title, String description, byte[] file, OffsetDateTime startedTime, OffsetDateTime expiredTime, OffsetDateTime createdTime, OffsetDateTime updatedTime) {
        this.id = id;
        this.courseId = courseId;
        this.type = type;
        this.title = title;
        this.description = description;
        this.file = file;
        this.startedTime = startedTime;
        this.expiredTime = expiredTime;
        this.createdTime = createdTime;
        this.updatedTime = updatedTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public byte[] getFile() {
        return file;
    }

    public void setFile(byte[] file) {
        this.file = file;
    }

    public OffsetDateTime getStartedTime() {
        return startedTime;
    }

    public void setStartedTime(OffsetDateTime startedTime) {
        this.startedTime = startedTime;
    }

    public OffsetDateTime getExpiredTime() {
        return expiredTime;
    }

    public void setExpiredTime(OffsetDateTime expiredTime) {
        this.expiredTime = expiredTime;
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
