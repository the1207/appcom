package groupe2.conversation.entities;

import groupe2.conversation.enumeration.ReceiptStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class MessageReceipt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "messageId")
    private Message message;
    @ManyToOne
    @JoinColumn(name="utilisateurId")
    private Utilisateur utilisateur;
    private LocalDateTime deliveredAt;
    private LocalDateTime readAt;
    private ReceiptStatus status;
}
