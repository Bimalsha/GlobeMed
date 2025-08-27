package bimalsha.entity;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "claimStatus")
public class ClaimStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 45)
    private String claimStatus;

    @OneToMany(mappedBy = "claimStatus")
    private List<Insurance> insurances;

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
     * @return the claimStatus
     */
    public String getClaimStatus() {
        return claimStatus;
    }

    /**
     * @param claimStatus the claimStatus to set
     */
    public void setClaimStatus(String claimStatus) {
        this.claimStatus = claimStatus;
    }

    /**
     * @return the insurances
     */
    public List<Insurance> getInsurances() {
        return insurances;
    }

    /**
     * @param insurances the insurances to set
     */
    public void setInsurances(List<Insurance> insurances) {
        this.insurances = insurances;
    }
}
