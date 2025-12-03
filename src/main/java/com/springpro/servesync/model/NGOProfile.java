package com.springpro.servesync.model;

import jakarta.persistence.*;
        import lombok.*;

@Entity
@Table(name = "ngo_profiles")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class NGOProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String organisationName;
    private String registrationNumber;
    private String address;
    private String contactNumber;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;   // user with ROLE_NGO
}

