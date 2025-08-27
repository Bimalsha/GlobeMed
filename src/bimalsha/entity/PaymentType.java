package bimalsha.entity;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "paymentType")
public class PaymentType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 45)
    private String paymentType;

    @OneToMany(mappedBy = "paymentType")
    private List<Appoinment> appoinments;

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
     * @return the paymentType
     */
    public String getPaymentType() {
        return paymentType;
    }

    /**
     * @param paymentType the paymentType to set
     */
    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    /**
     * @return the appoinments
     */
    public List<Appoinment> getAppoinments() {
        return appoinments;
    }

    /**
     * @param appoinments the appoinments to set
     */
    public void setAppoinments(List<Appoinment> appoinments) {
        this.appoinments = appoinments;
    }
}
