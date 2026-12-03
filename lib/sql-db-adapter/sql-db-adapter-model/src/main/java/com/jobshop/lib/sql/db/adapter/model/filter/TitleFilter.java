package com.jobshop.lib.sql.db.adapter.model.filter;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * {@code titleEn} / {@code titleAr}: exact match, ignoring case. {@code titleSearch}: either title contains it,
 * ignoring case.
 */
@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class TitleFilter {
    private String titleEn;
    private String titleAr;
    private String titleSearch;
}
