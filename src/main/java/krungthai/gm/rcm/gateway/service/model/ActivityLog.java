package krungthai.gm.rcm.gateway.service.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Data
@ToString
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tb_m_adm_activity_log")
@Builder
public class ActivityLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "action")
    private String action;

    @Column(name = "request_id")
    private String requestId;

    @Column(name = "token_id")
    private String tokenId;

    @Column(name = "menu")
    private String menu;

    @Column(name = "descriptions")
    private String description;

    @Column(name = "client_ip")
    private String clientIp;

    @Column(name = "json_request")
    private String jsonRequest;

    @Column(name = "json_response")
    private String jsonResponse;

    @Column(name = "action_by")
    private String actionBy;

    //	@Temporal(TIMESTAMP)
    @Column(name = "action_date")
    private LocalDateTime actionDate;

}
