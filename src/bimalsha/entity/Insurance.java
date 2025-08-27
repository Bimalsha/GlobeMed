package bimalsha.entity;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "insurance")
public class Insurance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "insurenceProvider_id", nullable = false)
    private InsurenceProvider insurenceProvider;

    @Column(nullable = false, length = 25)
    private String policyNumber;

    @Column(nullable = false, length = 25)
    private String referenceNumber;

    @Column(nullable = false, length = 45)
    private String amount;

    @ManyToOne
    @JoinColumn(name = "claimStatus_id", nullable = false)
    private ClaimStatus claimStatus;

    @OneToMany(mappedBy = "insurance")
    private List<Billing> billings;

    // Getters and Setters

    /**
     * @return the id
     */
    public int getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * @return the insurenceProvider
     */
    public InsurenceProvider getInsurenceProvider() {
        return insurenceProvider;
    }

    /**
     * @param insurenceProvider the insurenceProvider to set
     */
    public void setInsurenceProvider(InsurenceProvider insurenceProvider) {
        this.insurenceProvider = insurenceProvider;
    }

    /**
     * @return the policyNumber
     */
    public String getPolicyNumber() {
        return policyNumber;
    }

    /**
     * @param policyNumber the policyNumber to set
     */
    public void setPolicyNumber(String policyNumber) {
        this.policyNumber = policyNumber;
    }

    /**
     * @return the referenceNumber
     */
    public String getReferenceNumber() {
        return referenceNumber;
    }

    /**
     * @param referenceNumber the referenceNumber to set
     */
    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    /**
     * @return the amount
     */
    public String getAmount() {
        return amount;
    }

    /**
     * @param amount the amount to set
     */
    public void setAmount(String amount) {
        this.amount = amount;
    }

    /**
     * @return the claimStatus
     */
    public ClaimStatus getClaimStatus() {
        return claimStatus;
    }

    /**
     * @param claimStatus the claimStatus to set
     */
    public void setClaimStatus(ClaimStatus claimStatus) {
        this.claimStatus = claimStatus;
    }

    /**
     * @return the billings
     */
    public List<Billing> getBillings() {
        return billings;
    }

    /**
     * @param billings the billings to set
     */
    public void setBillings(List<Billing> billings) {
        this.billings = billings;
    }
}
