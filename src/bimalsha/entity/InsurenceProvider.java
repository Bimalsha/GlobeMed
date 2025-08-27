package bimalsha.entity;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "insurenceProvider")
public class InsurenceProvider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 150)
    private String provider;

    @OneToMany(mappedBy = "insurenceProvider")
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
     * @return the provider
     */
    public String getProvider() {
        return provider;
    }

    /**
     * @param provider the provider to set
     */
    public void setProvider(String provider) {
        this.provider = provider;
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
