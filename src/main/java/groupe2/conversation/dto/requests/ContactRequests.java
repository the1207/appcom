package groupe2.conversation.dto.requests;

import groupe2.conversation.entities.Utilisateur;

import java.time.LocalDateTime;
import java.util.UUID;

public record ContactRequests(
        Utilisateur utilisateur,
        UUID contactUserId,
        String nickname,
        Boolean blocked,
        Boolean favorite
) {
}
