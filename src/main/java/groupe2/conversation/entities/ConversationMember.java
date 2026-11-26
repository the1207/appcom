package groupe2.conversation.entities;

import groupe2.conversation.enumeration.Role;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jdk.jshell.execution.Util;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;
@NoArgsConstructor
@AllArgsConstructor

public class ConversationMember {
    @ManyToOne
    @JoinColumn(name = "conversationId")
    private Conversation conversation;
    @ManyToOne
    @JoinColumn(name="utilisateurId")
    private Utilisateur utilisateur;
    private Role MemberRole;
    private LocalDateTime joinedAt;
    private Boolean muted;
    private Boolean archived;
    private UUID lastReadMessageId;
}
