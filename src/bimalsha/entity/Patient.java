package bimalsha.entity;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "patient")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 100)
    private String fullName;

    @Column(nullable = false, length = 45)
    private String age;

    @Column(nullable = false, length = 10)
    private String contact;

    @Column(nullable = false, length = 250)
    private String address;

    @ManyToOne
    @JoinColumn(name = "gender_id", nullable = false)
    private Gender gender;

    @Column(length = 12)
    private String nic;

    @Temporal(TemporalType.DATE)
    private Date date;

    @OneToMany(mappedBy = "patient")
    private List<Appoinment> appoinments;

    @OneToMany(mappedBy = "patient")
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
     * @return the fullName
     */
    public String getFullName() {
        return fullName;
    }

    /**
     * @param fullName the fullName to set
     */
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    /**
     * @return the age
     */
    public String getAge() {
        return age;
    }

    /**
     * @param age the age to set
     */
    public void setAge(String age) {
        this.age = age;
    }

    /**
     * @return the contact
     */
    public String getContact() {
        return contact;
    }

    /**
     * @param contact the contact to set
     */
    public void setContact(String contact) {
        this.contact = contact;
    }

    /**
     * @return the address
     */
    public String getAddress() {
        return address;
    }

    /**
     * @param address the address to set
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * @return the gender
     */
    public Gender getGender() {
        return gender;
    }

    /**
     * @param gender the gender to set
     */
    public void setGender(Gender gender) {
        this.gender = gender;
    }

    /**
     * @return the nic
     */
    public String getNic() {
        return nic;
    }

    /**
     * @param nic the nic to set
     */
    public void setNic(String nic) {
        this.nic = nic;
    }

    /**
     * @return the date
     */
    public Date getDate() {
        return date;
    }

    /**
     * @param date the date to set
     */
    public void setDate(Date date) {
        this.date = date;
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
