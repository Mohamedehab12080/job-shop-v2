package com.jobshop.lib.user.adapter.mock.model.data;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MockUser {
    private Long id;
    private String username;
    private String firstName;
    private String lastName;
    private List<Integer> roleIds;
    private List<String> scopes;
}
