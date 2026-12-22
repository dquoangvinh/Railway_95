package com.vti.dto;

import com.vti.entity.Role;

public record LoginInfoDto(Integer id, String username, String fullname, Role role) {
}
