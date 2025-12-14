package com.example.onboarding.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
//import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "application_onboarding")
public class ApplicationOnboardingRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "app_id", nullable = false, unique = true)
    private Long appID;

    @Column(name = "target_month")
    private String targetMonth;

    @Column(name = "platform")
    private String platform;

    @Column(name = "overall_status")
    private String overallStatus;

    @Column(name = "na_reason")
    private String naReason;

    @Column(name = "deloitte_lead")
    private String deloitteLead;

    @Column(name = "att_lead")
    private String attLead;

    @Column(name = "sit_lead")
    private String sitLead;

    @Column(name = "developer")
    private String developer;

    @Column(name = "connector")
    private String connector;

    @Column(name = "current_phase")
    private String currentPhase;

    @Column(name = "sp_requirements")
    private String spRequirements;

    @Column(name = "entra_authz")
    private String entraAuthZ;

    @Column(name = "workbook_compliance")
    private String workbookCompliance;

    @Column(name = "design")
    private String design;

    @Column(name = "development")
    private String development;

    @Column(name = "sit")
    private String sit;

    @Column(name = "stage_deploy_req")
    private String stageDeployReq;

    @Column(name = "stage_merge")
    private String stageMerge;

    @Column(name = "stage_deploy")
    private String stageDeploy;

    @Column(name = "uat")
    private String uat;

    @Column(name = "prod_merge")
    private String prodMerge;

    @Column(name = "prod_deploy")
    private String prodDeploy;

    @Column(name = "prod_go_live")
    private String prodGoLive;

    @Column(name = "pvt")
    private String pvt;

    @Column(name = "comments")
    private String comments;

    public Long getId() {
        return id;
    }

    public Long getAppId() {
        return appID;
    }

    public void setAppId(Long appID) {
        this.appID = appID;
    }

    public String getTargetMonth() {
        return targetMonth;
    }

    public void setTargetMonth(String targetMonth) {
        this.targetMonth = targetMonth;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getOverallStatus() {
        return overallStatus;
    }

    public void setOverallStatus(String overallStatus) {
        this.overallStatus = overallStatus;
    }

    public String getNaReason() {
        return naReason;
    }

    public void setNaReason(String naReason) {
        this.naReason = naReason;
    }

    public String getDeloitteLead() {
        return deloitteLead;
    }

    public void setDeloitteLead(String deloitteLead) {
        this.deloitteLead = deloitteLead;
    }

    public String getAttLead() {
        return attLead;
    }

    public void setAttLead(String attLead) {
        this.attLead = attLead;
    }

    public String getSitLead() {
        return sitLead;
    }

    public void setSitLead(String sitLead) {
        this.sitLead = sitLead;
    }

    public String getDeveloper() {
        return developer;
    }

    public void setDeveloper(String developer) {
        this.developer = developer;
    }

    public String getConnector() {
        return connector;
    }

    public void setConnetor(String connector) {
        this.connector = connector;
    }

    public String getCurrentPhase() {
        return currentPhase;
    }

    public void setCurrentPhase(String currentPhase) {
        this.currentPhase = currentPhase;
    }

    public String getSpRequirements() {
        return spRequirements;
    }

    public void setSpRequirements(String spRequirements) {
        this.spRequirements = spRequirements;
    }

    public String getEntraAuthZ() {
        return entraAuthZ;
    }

    public void setEntraAuthZ(String entraAuthZ) {
        this.entraAuthZ = entraAuthZ;
    }

    public String getWorkbookCompliance() {
        return workbookCompliance;
    }

    public void setWorkbookCompliance(String workbookCompliance) {
        this.workbookCompliance = workbookCompliance;
    }

    public String getDesign() {
        return design;
    }

    public void setDesign(String design) {
        this.design = design;
    }

    public String getDevelopent() {
        return development;
    }

    public void setDevelopment(String development) {
        this.development = development;
    }

    public String getSit() {
        return sit;
    }

    public void setSit(String sit) {
        this.sit = sit;
    }

    public String getStageDeployReq() {
        return stageDeployReq;
    }

    public void setStageDepoloyReq(String stageDeployReq) {
        this.stageDeployReq = stageDeployReq;
    }

    public String getStageMerge() {
        return stageMerge;
    }

    public void setStageMerge(String stageMerge) {
        this.stageMerge = stageMerge;
    }

    public String getStageDeploy() {
        return stageDeploy;
    }

    public void setStageDeploy(String stageDeploy) {
        this.stageDeploy = stageDeploy;
    }

    public String getUat() {
        return uat;
    }

    public void setUat(String uat) {
        this.uat = uat;
    }

    public String getProdMerge() {
        return prodMerge;
    }

    public void setProdMerge(String prodMerge) {
        this.prodMerge = prodMerge;
    }

    public String getProdDeploy() {
        return prodDeploy;
    }

    public void setProdDeploy(String prodDeploy) {
        this.prodDeploy = prodDeploy;
    }

    public String getProdGoLive() {
        return prodGoLive;
    }

    public void setProdGoLive(String prodGoLive) {
        this.prodGoLive = prodGoLive;
    }

    public String getPvt() {
        return pvt;
    }

    public void setPvt(String pvt) {
        this.pvt = pvt;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }
}
