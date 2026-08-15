package org.mohamed.taskmanagement.Entities;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "project")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EntityListeners(AuditingEntityListener.class)
public class Project {


    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id"  , nullable = false , updatable = false)
    private UUID id ;

    @Column(name = "name" , nullable = false)
    private String name;

    @Column(name = "description" )
    private String description;

    @OneToMany(mappedBy = "project" , cascade = CascadeType.ALL)
    private List<Task> tasks  = new ArrayList<>();

    @Column(name = "start_date")
    private LocalDateTime start;

    @Column(name = "end_date")
    private LocalDateTime end;

    @CreatedDate
    @Column(name = "created_at", updatable = false, nullable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

}
