package com.jobshop.platform.user.model.entity;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "usr_role")
public class UsrRole {

    @Id
    @Column(name = "id")
    private Integer id;

    @Basic
    @Column(name = "role_name", nullable = false, unique = true, length = 40)
    private String roleName;

    @Basic
    @Column(name = "title_en", nullable = false, length = 100)
    private String titleEn;

    @Basic
    @Column(name = "title_ar", nullable = false, length = 100)
    private String titleAr;
}
