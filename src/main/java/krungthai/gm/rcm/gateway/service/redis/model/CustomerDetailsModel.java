package krungthai.gm.rcm.gateway.service.redis.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

@Getter
@Setter
@Builder
@RedisHash
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDetailsModel {

    @Id
    private String cifNo;
    private String parentCifNo;
    private String thaiTitleName;
    private String thaiName;
    private String thaiFirstName;
    private String thaiMiddleName;
    private String thaiLastName;
    private String engTitleName;
    private String engFirstName;
    private String engMiddleName;
    private String engLastName;
    private String residenceCode;
    private String nationality;
    private String custTypeCode;
    private String involvedPartyType;
    private String cardNumber;
    private String cardType;
    private String businessType;
    private String birthDate;
    private String taxId;
    private String engName;
    private String sex;
    private String address1;
    private String address2;
    private String address3;
    private String zip;
    private String telNo;
    private String email;
    private String refDBankCode;
    private String refDAcctNo;
    private String age;
    private String version;

}
