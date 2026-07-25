package com.nourishlink.sponsor.entity;

import com.nourishlink.user.entity.User;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Table(name = "sponsors")
public class Sponsor {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "company_name")
    private String companyName;

    @Column(name = "csr_tax_id")
    private String csrTaxId;

    @Column(name = "total_funded_amount", precision = 12, scale = 2)
    private BigDecimal totalFundedAmount = BigDecimal.ZERO;

    @Column(name = "total_meals_funded")
    private Integer totalMealsFunded = 0;

    @Column(name = "is_deleted", nullable = false)
    private Boolean isDeleted = false;

    @Column(name = "deleted_at")
    private ZonedDateTime deletedAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private ZonedDateTime updatedAt;

    @Version
    private Long version;

    public Sponsor() {}

    public Sponsor(UUID id, User user, String companyName, String csrTaxId, BigDecimal totalFundedAmount, Integer totalMealsFunded, Boolean isDeleted, ZonedDateTime deletedAt, ZonedDateTime createdAt, ZonedDateTime updatedAt, Long version) {
        this.id = id;
        this.user = user;
        this.companyName = companyName;
        this.csrTaxId = csrTaxId;
        this.totalFundedAmount = totalFundedAmount != null ? totalFundedAmount : BigDecimal.ZERO;
        this.totalMealsFunded = totalMealsFunded != null ? totalMealsFunded : 0;
        this.isDeleted = isDeleted != null ? isDeleted : false;
        this.deletedAt = deletedAt;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.version = version;
    }

    @PrePersist
    protected void onCreate() {
        ZonedDateTime now = ZonedDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = ZonedDateTime.now();
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private UUID id;
        private User user;
        private String companyName;
        private String csrTaxId;
        private BigDecimal totalFundedAmount = BigDecimal.ZERO;
        private Integer totalMealsFunded = 0;
        private Boolean isDeleted = false;
        private ZonedDateTime deletedAt;
        private ZonedDateTime createdAt;
        private ZonedDateTime updatedAt;
        private Long version;

        public Builder id(UUID id) { this.id = id; return this; }
        public Builder user(User user) { this.user = user; return this; }
        public Builder companyName(String companyName) { this.companyName = companyName; return this; }
        public Builder csrTaxId(String csrTaxId) { this.csrTaxId = csrTaxId; return this; }
        public Builder totalFundedAmount(BigDecimal totalFundedAmount) { this.totalFundedAmount = totalFundedAmount; return this; }
        public Builder totalMealsFunded(Integer totalMealsFunded) { this.totalMealsFunded = totalMealsFunded; return this; }
        public Builder isDeleted(Boolean isDeleted) { this.isDeleted = isDeleted; return this; }
        public Builder deletedAt(ZonedDateTime deletedAt) { this.deletedAt = deletedAt; return this; }
        public Builder createdAt(ZonedDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Builder updatedAt(ZonedDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public Builder version(Long version) { this.version = version; return this; }

        public Sponsor build() {
            return new Sponsor(id, user, companyName, csrTaxId, totalFundedAmount, totalMealsFunded, isDeleted, deletedAt, createdAt, updatedAt, version);
        }
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public String getCsrTaxId() { return csrTaxId; }
    public void setCsrTaxId(String csrTaxId) { this.csrTaxId = csrTaxId; }
    public BigDecimal getTotalFundedAmount() { return totalFundedAmount; }
    public void setTotalFundedAmount(BigDecimal totalFundedAmount) { this.totalFundedAmount = totalFundedAmount; }
    public Integer getTotalMealsFunded() { return totalMealsFunded; }
    public void setTotalMealsFunded(Integer totalMealsFunded) { this.totalMealsFunded = totalMealsFunded; }
    public Boolean getIsDeleted() { return isDeleted; }
    public void setIsDeleted(Boolean isDeleted) { this.isDeleted = isDeleted; }
    public ZonedDateTime getDeletedAt() { return deletedAt; }
    public void setDeletedAt(ZonedDateTime deletedAt) { this.deletedAt = deletedAt; }
    public ZonedDateTime getCreatedAt() { return createdAt; }
    public ZonedDateTime getUpdatedAt() { return updatedAt; }
    public Long getVersion() { return version; }
}
