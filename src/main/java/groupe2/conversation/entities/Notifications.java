package groupe2.conversation.entities;

import groupe2.conversation.enumeration.NotificationType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Notifications {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private UUID recipientId;
    @ManyToOne
    @JoinColumn(name = "messageId")
    private Message message;
    private String title;
    private String content;
    private NotificationType type;
    private Boolean read;
    private LocalDateTime createdAt;

}
