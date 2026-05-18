package com.apartments.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "apartment")
@Data
public class Apartment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long apartmentId;

    private String apartmentName;

    private String apartmentAssociationName;

    private Integer floorCount;

    private String securityType;

    private String city;

    private Long pincode;

    private String state;

    private String countryCode;

    private Long phonenumber;

    private String emailId;

    private LocalDateTime createdAt;

    private LocalDateTime updateAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updateAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        updateAt = LocalDateTime.now();
    }

    public Long getApartmentId() {
        return apartmentId;
    }

    public String getApartmentName() {
        return apartmentName;
    }

    public String getApartmentAssociationName() {
        return apartmentAssociationName;
    }

    public void setApartmentId(Long apartmentId) {
        this.apartmentId = apartmentId;
    }

    public void setApartmentName(String apartmentName) {
        this.apartmentName = apartmentName;
    }

    public void setApartmentAssociationName(String apartmentAssociationName) {
        this.apartmentAssociationName = apartmentAssociationName;
    }

    public void setFloorCount(Integer floorCount) {
        this.floorCount = floorCount;
    }

    public void setSecurityType(String securityType) {
        this.securityType = securityType;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setPincode(Long pincode) {
        this.pincode = pincode;
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public void setPhonenumber(Long phonenumber) {
        this.phonenumber = phonenumber;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdateAt(LocalDateTime updateAt) {
        this.updateAt = updateAt;
    }

    public Integer getFloorCount() {
        return floorCount;
    }

    public String getSecurityType() {
        return securityType;
    }

    public String getCity() {
        return city;
    }

    public Long getPincode() {
        return pincode;
    }

    public String getState() {
        return state;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public Long getPhonenumber() {
        return phonenumber;
    }

    public String getEmailId() {
        return emailId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdateAt() {
        return updateAt;
    }
}