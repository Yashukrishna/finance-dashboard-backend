package com.financeapp.financedashboard.security;

import com.financeapp.financedashboard.model.Role;
public class RoleBasedAccess {

    public static void checkAdmin(Role role) {
        if (role != Role.ADMIN) {
            throw new RuntimeException("Access Denied: Admin only");
        }
    }

    public static void checkAnalystOrAdmin(Role role) {
        if (role == Role.VIEWER) {
            throw new RuntimeException("Access Denied");
        }
    }
}
