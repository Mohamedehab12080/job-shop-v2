package com.jobshop.lib.common.model.event.data;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LookupEventData implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private TitleEventData title;

}
