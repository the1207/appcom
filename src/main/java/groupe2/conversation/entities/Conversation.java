package groupe2.conversation.entities;

import groupe2.conversation.enumeration.ConversationType;
import jakarta.persistence.*;
import jnr.constants.platform.Local;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Conversation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToMany
    @JoinColumn(name = "ConversationMemberID")
    private ConversationMember conversationMember;
    @OneToMany
    @JoinColumn(name = "MessageId")
    private Message message;
    @OneToMany
    @JoinColumn(name = "groupId")
    private Group group;
    private ConversationType type;
    private String name;
    private String description;
    private UUID createdBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Boolean active;
}
