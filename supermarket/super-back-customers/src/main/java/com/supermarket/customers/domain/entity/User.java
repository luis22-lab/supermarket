package com.supermarket.customers.domain.entity;

import java.time.Instant;

public interface User {

        long getId();
        String getUserName();
        String getPassword();
        String getNames();
        String getRol();
        Boolean getActive();
        Integer getFailedAttemps();
        Boolean getLocked();
        Instant getLockUntil();
        Boolean getMustChangePassword();
        Instant getLastLoginAt();
}
