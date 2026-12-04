package groupe2.conversation.dto.requests;

import groupe2.conversation.entities.Utilisateur;

import java.time.LocalDateTime;

public record AppareilRequests(
        Utilisateur utilisateur,
        String deviceName,
        String deviceType,
        String devicePublicKey,
        String deviceIdentifier,
        Boolean active
) {
}
