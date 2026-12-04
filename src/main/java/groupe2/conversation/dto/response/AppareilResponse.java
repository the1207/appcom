package groupe2.conversation.dto.response;

import groupe2.conversation.entities.Utilisateur;

import java.time.LocalDateTime;

public record AppareilResponse(
         Utilisateur utilisateur,
        String deviceName,
        String deviceType,
        String devicePublicKey,
        String deviceIdentifier,
        LocalDateTime lastConnection,
         Boolean active
) {
}
