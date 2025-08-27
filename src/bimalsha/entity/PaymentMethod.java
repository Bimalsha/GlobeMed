package bimalsha.entity;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "paymentMethod")
public class PaymentMethod {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 45)
    private String paymentMethod;

    @OneToMany(mappedBy = "paymentMethod")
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
     * @return the paymentMethod
     */
    public String getPaymentMethod() {
        return paymentMethod;
    }

    /**
     * @param paymentMethod the paymentMethod to set
     */
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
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
