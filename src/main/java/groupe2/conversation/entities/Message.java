package groupe2.conversation.entities;

import groupe2.conversation.enumeration.MessageStatus;
import groupe2.conversation.enumeration.MessageType;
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
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "conversationId")
    private Conversation conversation;
    @OneToMany
    @JoinColumn(name = "messageReceiptId")
    private MessageReceipt messageReceipt;
    private UUID senderId;
    private String content;
    private MessageType type;
    private MessageStatus status;
    private LocalDateTime sentAt;
    private LocalDateTime editedAt;
    private UUID replyToMessageId;
    private Boolean forwarded;
    private Boolean edited;
    private Boolean deleted;
}
