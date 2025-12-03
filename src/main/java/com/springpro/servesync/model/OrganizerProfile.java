package com.springpro.servesync.model;

import jakarta.persistence.*;
        import lombok.*;

@Entity
@Table(name = "organizer_profiles")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class OrganizerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String organisationName;
    private String contactPerson;
    private String contactNumber;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;   // user with ROLE_ORGANIZER
}
