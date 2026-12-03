package com.jobshop.platform.user.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "usr_role_scope")
public class UsrRoleScope {

    @EmbeddedId
    private UsrRoleScopeId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("roleId")
    @JoinColumn(name = "role_id", nullable = false)
    private UsrRole role;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("scopeId")
    @JoinColumn(name = "scope_id", nullable = false)
    private UsrScope scope;

    @Embeddable
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UsrRoleScopeId implements Serializable {
        @Column(name = "role_id")
        private Integer roleId;

        @Column(name = "scope_id")
        private Integer scopeId;
    }
}
