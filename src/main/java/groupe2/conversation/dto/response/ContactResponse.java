package groupe2.conversation.dto.response;

import groupe2.conversation.entities.Utilisateur;

import java.time.LocalDateTime;
import java.util.UUID;

public record ContactResponse(
        Utilisateur utilisateur,
        UUID contactUserId,
        String nickname,
        LocalDateTime addedAt,
        Boolean blocked,
        Boolean favorite
) {
}
