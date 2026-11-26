package groupe2.conversation.entities;

import groupe2.conversation.enumeration.UserStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Utilisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToMany
    @JoinColumn(name="AppareilId")
    private Appareil appareil;
    @OneToMany
    @JoinColumn(name="ConversationMemberId")
    private ConversationMember conversationMember;
    private String username;
    private String displayname;
    private String email;
    private String passwordHash;
    private String phoneNumber;
    private String profilePicture;
    private String bio;
    private UserStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime lastSeen;
    private Boolean active;

}
