package groupe2.conversation.entities;

import groupe2.conversation.enumeration.ServerStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class LocalServer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String serverName;
    private String localAddress;
    private Integer port;
    private ServerStatus status;
    private LocalDateTime startedAt;
    private LocalDateTime lastHeartbeat;
}
