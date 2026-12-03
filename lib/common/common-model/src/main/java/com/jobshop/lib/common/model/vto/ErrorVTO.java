package com.jobshop.lib.common.model.vto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.jobshop.lib.common.model.interfaces.Errors;

import java.text.MessageFormat;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ErrorVTO {
    private String code;
    private String messageEn;
    private String messageAr;
    private List<String> reqBodyErrors;

    public static ErrorVTO of(Errors error) {
        return ErrorVTO.builder().code(error.domain().name() + "-" + error.code())
                .messageEn(error.messageEn()).messageAr(error.messageAr()).build();
    }

    public static ErrorVTO of(Errors error, Object[] args) {
        return ErrorVTO.builder().code(error.domain().name() + "-" + error.code())
                .messageEn(MessageFormat.format(error.messageEn(), args)).messageAr(MessageFormat.format(error.messageAr(),args)).build();
    }
}
