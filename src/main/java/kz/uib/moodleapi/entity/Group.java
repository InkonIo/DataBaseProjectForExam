package kz.uib.moodleapi.entity;

import java.time.OffsetDateTime;

public class Group {
    private Long id;
    private Long specialityId;
    private String lang;
    private OffsetDateTime startedTime;
    private OffsetDateTime finishedTime;
    private OffsetDateTime createdTime;
    private OffsetDateTime updatedTime;

    public Group() {
    }

    public Group(Long id, Long specialityId, String lang, OffsetDateTime startedTime, OffsetDateTime finishedTime, OffsetDateTime createdTime, OffsetDateTime updatedTime) {
        this.id = id;
        this.specialityId = specialityId;
        this.lang = lang;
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

    public Long getSpecialityId() {
        return specialityId;
    }

    public void setSpecialityId(Long specialityId) {
        this.specialityId = specialityId;
    }

    public String getLang() {
        return lang;
    }

    public void setLang(String lang) {
        this.lang = lang;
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
