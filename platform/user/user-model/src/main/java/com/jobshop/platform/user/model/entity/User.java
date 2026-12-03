package com.jobshop.platform.user.model.entity;

import com.jobshop.lib.sql.db.adapter.model.entity.Activation;
import com.jobshop.lib.sql.db.adapter.model.entity.SoftDeletion;
import com.jobshop.lib.user.adapter.model.entity.CreationAudit;
import com.jobshop.lib.user.adapter.model.entity.ModificationAudit;
import com.jobshop.lib.user.adapter.model.interfaces.CreationAudited;
import com.jobshop.lib.user.adapter.model.interfaces.ModificationAudited;
import com.jobshop.platform.user.model.enums.UserRoleType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "usr_user")
public class User implements CreationAudited, ModificationAudited {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "first_name", length = 100)
    private String firstName;

    @Column(name = "last_name", length = 100)
    private String lastName;

    @Column(name = "user_name", nullable = false, length = 150)
    private String userName;

    @Column(name = "email", nullable = false, unique = true, length = 200)
    private String email;

    @Column(name = "password_hash", nullable = false, length = 200)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false, length = 30)
    private UserRoleType role;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "role_id", nullable = false)
    private UsrRole roleEntity;

    @Column(name = "address", length = 255)
    private String address;

    @Column(name = "picture", length = 500)
    private String picture;

    @Column(name = "cover_image", length = 500)
    private String coverImage;

    @Column(name = "gender", length = 20)
    private String gender;

    @Column(name = "is_enabled", nullable = false)
    @Builder.Default
    private Boolean isEnabled = true;

    @Column(name = "is_login_with_google", nullable = false)
    @Builder.Default
    private Boolean isLoginWithGoogle = false;

    @Column(name = "default_language", nullable = false, length = 10)
    @Builder.Default
    private String defaultLanguage = "EN";

    @ElementCollection
    @CollectionTable(name = "usr_user_contact", joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "contact_value", nullable = false, length = 150)
    @Builder.Default
    private List<String> contacts = new ArrayList<>();

    @Embedded
    @Builder.Default
    private CreationAudit creation = new CreationAudit();

    @Embedded
    @Builder.Default
    private ModificationAudit lastModification = new ModificationAudit();

    @Embedded
    @Builder.Default
    private Activation activation = Activation.builder().build();

    @Embedded
    @Builder.Default
    private SoftDeletion softDeletion = SoftDeletion.builder().build();
}
