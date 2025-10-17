package kz.uib.moodleapi.entity;

import java.time.OffsetDateTime;

public class User {
    private Long id;
    private String fio;
    private String dateOfBirth; // Changed to String
    private String address;
    private String bankCardNumber;
    private String barCode;
    private String password;
    private String phoneNumber;
    private String email;
    private String iin;
    private Boolean isMale;
    private Boolean isResident;
    private OffsetDateTime createdTime;
    private OffsetDateTime updatedTime;

    public User() {
    }

    public User(Long id, String fio, String dateOfBirth, String address, String bankCardNumber, String barCode, String password, String phoneNumber, String email, String iin, Boolean isMale, Boolean isResident, OffsetDateTime createdTime, OffsetDateTime updatedTime) {
        this.id = id;
        this.fio = fio;
        this.dateOfBirth = dateOfBirth;
        this.address = address;
        this.bankCardNumber = bankCardNumber;
        this.barCode = barCode;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.iin = iin;
        this.isMale = isMale;
        this.isResident = isResident;
        this.createdTime = createdTime;
        this.updatedTime = updatedTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFio() {
        return fio;
    }

    public void setFio(String fio) {
        this.fio = fio;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getBankCardNumber() {
        return bankCardNumber;
    }

    public void setBankCardNumber(String bankCardNumber) {
        this.bankCardNumber = bankCardNumber;
    }

    public String getBarCode() {
        return barCode;
    }

    public void setBarCode(String barCode) {
        this.barCode = barCode;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getIin() {
        return iin;
    }

    public void setIin(String iin) {
        this.iin = iin;
    }

    public Boolean getIsMale() {
        return isMale;
    }

    public void setIsMale(Boolean isMale) {
        this.isMale = isMale;
    }

    public Boolean getIsResident() {
        return isResident;
    }

    public void setIsResident(Boolean isResident) {
        this.isResident = isResident;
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
