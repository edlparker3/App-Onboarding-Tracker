package com.example.onboarding.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "applications")
public class ApplicationInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "itap_id", nullable = false, unique = true)
    private String itapid;

    @NotBlank
    @Column(name = "application_name", nullable = false)
    private String appName;

    @Column(name = "sox")
    private String sox;

    @Column(name = "app_AVP")
    private String appAVP;

    @Column(name = "app_owner")
    private String appOwner;

    @Column(name = "it_owner")
    private String itOwner;

    @Column(name = "app_tech_poc")
    private String appTechPOC;

    @Column(name = "db_poc")
    private String dbPOC;

    @Column(name = "db_type")
    private String dbType;

    @Column(name = "os_poc")
    private String osPOC;

    @Column(name = "os_type")
    private String osType;

    public Long getId() {
        return id;
    }

    public String getITAPID() {
        return itapid;
    }

    public void setITAPID(String itapid) {
        this.itapid = itapid;
    }

    public String getAppName() {
        return appName;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }

    public String getSox() {
        return sox;
    }

    public void setSox(String sox) {
        this.sox = sox;
    }
    
    public String getAppAVP() {
        return appAVP;
    }

    public void setAppAVP(String appAVP) {
        this.appAVP = appAVP;
    }

    public String getAppOwner() {
        return appOwner;
    }

    public void setAppOwner(String appOwner) {
        this.appOwner = appOwner;
    }

    public String getITOwner() {
        return itOwner;
    }

    public void setITOwner(String itOwner) {
        this.itOwner = itOwner;
    }

    public String getAppTechPOC() {
        return appTechPOC;
    }

    public void setTechPOC(String appTechPOC) {
        this.appTechPOC = appTechPOC;
    }

    public String getdbPOC() {
        return dbPOC;
    }

    public void setDBPOC(String dbPOC) {
        this.dbPOC = dbPOC;
    }

    public String getdbType() {
        return dbType;
    }

    public void setDBType(String dbType) {
        this.dbType = dbType;
    }
    
    public String getOSPOC() {
        return osPOC;
    }

    public void setOSPOC(String osPOC) {
        this.osPOC = osPOC;
    }

    public String getOSType() {
        return osType;
    }

    public void setOSType(String osType) {
        this.osType = osType;
    }
}