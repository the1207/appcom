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
public class Contact {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name="UtilisateurId")
    private Utilisateur utilisateur;
    private UUID contactUserId;
    private String nickname;
    private LocalDateTime addedAt;
    private Boolean blocked;
    private Boolean favorite;
}
