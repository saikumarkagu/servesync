package com.springpro.servesync.model;

import jakarta.persistence.*;
        import lombok.*;

        import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;    // login id

    @Column(nullable = false)
    private String password;   // encoded

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String email;

    private boolean enabled = true;

    // many-to-many roles
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();

    // optional one-to-one profiles:
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private NGOProfile ngoProfile;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private OrganizerProfile organizerProfile;
}

