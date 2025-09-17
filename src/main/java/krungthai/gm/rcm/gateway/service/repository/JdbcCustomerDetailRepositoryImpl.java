package krungthai.gm.rcm.gateway.service.repository;

import krungthai.gm.rcm.gateway.service.redis.model.CustomerDetailsModel;
import krungthai.gm.rcm.gateway.service.utils.ExceptionUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class JdbcCustomerDetailRepositoryImpl implements JdbcCustomerDetailRepository {

    private final JdbcTemplate jdbcTemplate;

    public List<CustomerDetailsModel> getAllCustomerDetails() {
        List<CustomerDetailsModel> customerDetailsModelList;
        try {
            String sql = "SELECT cif_no, parent_cif_no, thai_title_name, thai_name, thai_first_name, " +
                    "thai_middle_name, thai_last_name, eng_title_name, eng_name, eng_first_name, " +
                    "eng_middle_name, eng_last_name, residence_code, nationality, cust_type_code, " +
                    "involved_party_type, card_number, card_type, business_type, birth_date, tax_id, " +
                    "sex, address1, address2, address3, zip_code, telephone_no, email," +
                    "refd_bank_code, refd_acct_no, age, version " +
                    "FROM tb_t_customer_detail";

            customerDetailsModelList = jdbcTemplate.query(sql, (rs, rowNum) -> {
                CustomerDetailsModel customerDetail = new CustomerDetailsModel();
                customerDetail.setCifNo(rs.getString("cif_no"));
                customerDetail.setParentCifNo(rs.getString("parent_cif_no"));
                customerDetail.setThaiTitleName(rs.getString("thai_title_name"));
                customerDetail.setThaiName(rs.getString("thai_name"));
                customerDetail.setThaiFirstName(rs.getString("thai_first_name"));
                customerDetail.setThaiMiddleName(rs.getString("thai_middle_name"));
                customerDetail.setThaiLastName(rs.getString("thai_last_name"));
                customerDetail.setEngTitleName(rs.getString("eng_title_name"));
                customerDetail.setEngName(rs.getString("eng_name"));
                customerDetail.setEngFirstName(rs.getString("eng_first_name"));
                customerDetail.setEngMiddleName(rs.getString("eng_middle_name"));
                customerDetail.setEngLastName(rs.getString("eng_last_name"));
                customerDetail.setResidenceCode(rs.getString("residence_code"));
                customerDetail.setNationality(rs.getString("nationality"));
                customerDetail.setCustTypeCode(rs.getString("cust_type_code"));
                customerDetail.setInvolvedPartyType(rs.getString("involved_party_type"));
                customerDetail.setCardNumber(rs.getString("card_number"));
                customerDetail.setCardType(rs.getString("card_type"));
                customerDetail.setBusinessType(rs.getString("business_type"));
                customerDetail.setBirthDate(rs.getString("birth_date"));
                customerDetail.setTaxId(rs.getString("tax_id"));
                customerDetail.setSex(rs.getString("sex"));
                customerDetail.setAddress1(rs.getString("address1"));
                customerDetail.setAddress2(rs.getString("address2"));
                customerDetail.setAddress3(rs.getString("address3"));
                customerDetail.setZip(rs.getString("zip_code"));
                customerDetail.setTelNo(rs.getString("telephone_no"));
                customerDetail.setEmail(rs.getString("email"));
                customerDetail.setRefDBankCode(rs.getString("refd_bank_code"));
                customerDetail.setRefDAcctNo(rs.getString("refd_acct_no"));
                customerDetail.setAge(rs.getString("age"));
                customerDetail.setVersion(rs.getString("version"));
                return customerDetail;
            });
        } catch (Exception e) {
            String message = ExceptionUtils.buildMessage(e);
            log.error("JDBC Exception occurred: {}", message);
            throw e;
        }
        return customerDetailsModelList;
    }

}
