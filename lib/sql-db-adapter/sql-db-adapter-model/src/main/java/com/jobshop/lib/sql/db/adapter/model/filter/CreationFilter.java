package com.jobshop.lib.sql.db.adapter.model.filter;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * {@code createdOnFrom} / {@code createdOnTo}: inclusive days. {@code createdById}: the creating user.
 */
@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class CreationFilter {
    private LocalDate createdOnFrom;
    private LocalDate createdOnTo;
    private Long createdById;
}
