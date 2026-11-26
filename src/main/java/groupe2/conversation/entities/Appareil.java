package groupe2.conversation.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Appareil {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name="UtilisateurId")
    private Utilisateur utilisateur;
    private String deviceName;
    private String deviceType;
    private String devicePublicKey;
    private String deviceIdentifier;
    private LocalDateTime lastConnection;
    private Boolean active;
}
