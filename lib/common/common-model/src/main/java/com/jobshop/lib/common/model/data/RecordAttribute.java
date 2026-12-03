package com.jobshop.lib.common.model.data;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.jobshop.lib.common.model.interfaces.RecordAttributes;

import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecordAttribute implements Serializable {
    private static final long serialVersionUID = 1L;

    private RecordAttributes attributeKey;
    private String attributeValue;
}
