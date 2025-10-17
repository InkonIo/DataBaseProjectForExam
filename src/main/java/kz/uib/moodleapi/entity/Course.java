package kz.uib.moodleapi.entity;

import java.time.OffsetDateTime;

public class Course {
    private Long id;
    private Long groupId;
    private OffsetDateTime startedTime;
    private OffsetDateTime finishedTime;
    private OffsetDateTime createdTime;
    private OffsetDateTime updatedTime;

    public Course() {
    }

    public Course(Long id, Long groupId, OffsetDateTime startedTime, OffsetDateTime finishedTime, OffsetDateTime createdTime, OffsetDateTime updatedTime) {
        this.id = id;
        this.groupId = groupId;
        this.startedTime = startedTime;
        this.finishedTime = finishedTime;
        this.createdTime = createdTime;
        this.updatedTime = updatedTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getGroupId() {
        return groupId;
    }

    public void setGroupId(Long groupId) {
        this.groupId = groupId;
    }

    public OffsetDateTime getStartedTime() {
        return startedTime;
    }

    public void setStartedTime(OffsetDateTime startedTime) {
        this.startedTime = startedTime;
    }

    public OffsetDateTime getFinishedTime() {
        return finishedTime;
    }

    public void setFinishedTime(OffsetDateTime finishedTime) {
        this.finishedTime = finishedTime;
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
