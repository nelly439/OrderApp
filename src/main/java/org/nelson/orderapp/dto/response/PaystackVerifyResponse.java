package org.nelson.orderapp.dto.response;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class PaystackVerifyResponse {
    private boolean status;
    private String message;
    private DataBody data;


    @Getter
    @Setter
    public class DataBody {
        private String status;
        private String reference;
        private BigDecimal amount;


        @JsonProperty("customer")
        private Customer customer;

        @Getter
        @Setter
        public class Customer {
            private String email;
        }
    }
}
