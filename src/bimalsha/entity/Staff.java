package bimalsha.entity;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "staff")
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 100)
    private String fullName;

    @Column(nullable = false, length = 45)
    private String staffcol;

    @ManyToOne
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;

    @Column(nullable = false, length = 10)
    private String contactNumber;

    @Column(nullable = false, length = 100)
    private String email;

    @Column(nullable = false, length = 12)
    private String nic;

    @ManyToOne
    @JoinColumn(name = "status_id", nullable = false)
    private Status status;

    @OneToMany(mappedBy = "staff")
    private List<TimeTable> timeTables;

    @OneToMany(mappedBy = "staff")
    private List<Appoinment> appoinments;

    // Getters and Setters
}
