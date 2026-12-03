package com.jobshop.lib.sql.db.adapter.model.filter;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * {@code lastModifiedOnFrom} / {@code lastModifiedOnTo}: inclusive days. {@code lastModifiedById}: the last modifying
 * user.
 */
@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class ModificationFilter {
    private LocalDate lastModifiedOnFrom;
    private LocalDate lastModifiedOnTo;
    private Long lastModifiedById;
}
