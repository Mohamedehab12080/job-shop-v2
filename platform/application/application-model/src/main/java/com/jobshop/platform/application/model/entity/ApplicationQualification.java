package com.jobshop.platform.application.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "app_application_qualification")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationQualification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "application_id", nullable = false)
    private Application application;

    @Column(name = "qualification_id", nullable = false)
    private Long qualificationId;

    @Column(name = "qualification_name", nullable = false, length = 150)
    private String qualificationName;

    @Column(name = "matched", nullable = false)
    private Boolean matched;
}
