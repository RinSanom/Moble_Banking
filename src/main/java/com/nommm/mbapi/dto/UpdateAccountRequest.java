package com.nommm.mbapi.dto;

import java.math.BigDecimal;

public record UpdateAccountRequest(
        String actCurrency,
        BigDecimal balance
) {
}
