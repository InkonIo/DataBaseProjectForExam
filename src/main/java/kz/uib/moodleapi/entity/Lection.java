package kz.uib.moodleapi.entity;

import java.time.OffsetDateTime;

public class Lection {

    private Long id;
    private String title;
    private String description;
    private byte[] file;

    private OffsetDateTime createdTime;
    private OffsetDateTime updatedTime;

    public Lection() {
    }

    public Lection(Long id, String title, String description, byte[] file, OffsetDateTime createdTime, OffsetDateTime updatedTime) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.file = file;
        this.createdTime = createdTime;
        this.updatedTime = updatedTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
