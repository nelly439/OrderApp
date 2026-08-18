package org.nelson.orderapp.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaystackInitResponse {
private boolean status;
private String message;
private PaystackDataBody data;


}
