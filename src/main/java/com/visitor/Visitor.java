package com.visitor;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Visitor {

    @Id
    private String email;

    private String fullName;
    private String mobileNumber;
    private String company;
    private String purpose;
    private String hostEmployee;
    private String photoPath;
    private String idProofPath;
    private String passCode;

    // NEW FIELD
    private String password;

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public String getHostEmployee() {
        return hostEmployee;
    }

    public void setHostEmployee(String hostEmployee) {
        this.hostEmployee = hostEmployee;
    }

    public String getPhotoPath() {
        return photoPath;
    }

    public void setPhotoPath(String photoPath) {
        this.photoPath = photoPath;
    }

    public String getIdProofPath() {
        return idProofPath;
    }

    public void setIdProofPath(String idProofPath) {
        this.idProofPath = idProofPath;
    }

    // NEW GETTER & SETTER

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    public String getPassCode() {
        return passCode;
    }

    public void setPassCode(String passCode) {
        this.passCode = passCode;
    }
}
