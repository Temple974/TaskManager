package TaskManager.model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "tasks")
public class tasks {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "титл не может быть пустым")
    @Column(name = "title")
    private String title;

    @Column(name = "description")
    private String description;


    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private TaskStatus status;

    @Column(name = "created_at")
    private LocalDate created_at;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User User;

    @PrePersist
    public void onCreate() {
        this.created_at = LocalDate.from(LocalDateTime.now());
    }

}
