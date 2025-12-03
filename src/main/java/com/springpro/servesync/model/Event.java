package com.springpro.servesync.model;

import jakarta.persistence.*;
        import lombok.*;

        import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "events")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 2000)
    private String description;

    private String location;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    // event created by NGO or ORGANIZER
    @ManyToOne
    @JoinColumn(name = "created_by_user_id")
    private User createdBy;

    // volunteers registered to this event
    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<VolunteerEvent> volunteerEvents = new HashSet<>();
}
