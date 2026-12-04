package groupe2.conversation.entities;

import groupe2.conversation.enumeration.SyncStatus;
import jakarta.persistence.*;
import jnr.constants.platform.Local;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class SyncQueue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "utilisateurId")
    private Utilisateur utilisateur;
    @ManyToOne
    @JoinColumn(name="messageId")
    private Message message;
    private String operation;
    private SyncStatus status;
    private  Integer retryCount;
    private LocalDateTime createdAt;
    private LocalDateTime synchronizedAt;

}
