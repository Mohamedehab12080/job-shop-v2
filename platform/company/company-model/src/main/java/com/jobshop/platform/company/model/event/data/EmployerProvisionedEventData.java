package com.jobshop.platform.company.model.event.data;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EmployerProvisionedEventData implements Serializable {
    private Long employerId;
    private Long employerUserId;
    private Long companyAdminId;
    private String companyName;
    private String email;
    private String userName;
}
