package com.springpro.servesync.model;

import jakarta.persistence.*;
        import lombok.*;

@Entity
@Table(name = "volunteer_events")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class VolunteerEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // volunteer user (ROLE_VOLUNTEER)
    @ManyToOne
    @JoinColumn(name = "volunteer_id", nullable = false)
    private User volunteer;

    @ManyToOne
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    @Enumerated(EnumType.STRING)
    private Status status = Status.REGISTERED;

    public enum Status {
        REGISTERED, CONFIRMED, COMPLETED, CANCELLED
    }
}
