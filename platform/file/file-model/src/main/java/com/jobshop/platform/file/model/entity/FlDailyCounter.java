package com.jobshop.platform.file.model.entity;

import com.jobshop.lib.user.adapter.model.entity.ModificationAudit;
import com.jobshop.lib.user.adapter.model.interfaces.ModificationAudited;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "fl_daily_counter")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FlDailyCounter implements ModificationAudited {

    @Id
    @Column(name = "id")
    private Integer id;

    @Column(name = "count", nullable = false)
    private Integer count = 0;

    @Embedded
    private ModificationAudit lastModification;
}
