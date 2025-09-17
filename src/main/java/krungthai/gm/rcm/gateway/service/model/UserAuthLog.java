package krungthai.gm.rcm.gateway.service.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "tb_t_adm_user_authen_log")
public class UserAuthLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "user_id")
    private String userId;

    @Column(name = "token_id")
    private String tokenId;

    @Column(name = "request_id")
    private String requestId;

    @Column(name = "client_device")
    private String clientDevice;

    @Column(name = "client_ip")
    private String clientIp;

    @Column(name = "remote_addr")
    private String remoteAddr;

    @Column(name = "remote_host")
    private String remoteHost;

    @Column(name = "remote_port")
    private String remotePort;

    @Column(name = "user_agent")
    private String userAgent;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @Column(name = "login_time")
    private LocalDateTime loginTime;

    @Column(name = "logout_time")
    private LocalDateTime logoutTime;

    @Column(name = "remark")
    private String remark;
}
