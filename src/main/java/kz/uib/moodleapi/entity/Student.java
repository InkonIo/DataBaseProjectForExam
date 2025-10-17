package kz.uib.moodleapi.entity;

import java.time.OffsetDateTime;

public class Student {
    private Long id;
    private Long userId;
    private Long groupId;
    private boolean hasGrant;
    private OffsetDateTime educationStartedTime;

    public Student() {
    }

    public Student(Long id, Long userId, Long groupId, boolean hasGrant, OffsetDateTime educationStartedTime) {
        this.id = id;
        this.userId = userId;
        this.groupId = groupId;
        this.hasGrant = hasGrant;
        this.educationStartedTime = educationStartedTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getGroupId() {
        return groupId;
    }

    public void setGroupId(Long groupId) {
        this.groupId = groupId;
    }

    public boolean isHasGrant() {
        return hasGrant;
    }

    public void setHasGrant(boolean hasGrant) {
        this.hasGrant = hasGrant;
    }

    public OffsetDateTime getEducationStartedTime() {
        return educationStartedTime;
    }

    public void setEducationStartedTime(OffsetDateTime educationStartedTime) {
        this.educationStartedTime = educationStartedTime;
    }
}
