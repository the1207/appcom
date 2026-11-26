package groupe2.conversation.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Group {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "conversationId")
    private Conversation conversation;
    private String description;
    private String groupPicture;
    private UUID createdBy;
    private LocalDateTime createdAt;
    private Integer maxMembers;
}
