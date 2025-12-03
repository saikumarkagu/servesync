package com.springpro.servesync.model;

import jakarta.persistence.*;
        import lombok.*;

        import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "donations")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Donation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // donor user (ROLE_DONOR)
    @ManyToOne
    @JoinColumn(name = "donor_id", nullable = false)
    private User donor;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;        // optional: donation can be attached to event

    @Column(nullable = false)
    private BigDecimal amount;

    private LocalDateTime donatedAt = LocalDateTime.now();

    private String message;
}
