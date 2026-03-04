package com.mysql.jdbc;

import java.sql.SQLException;

/* loaded from: classes.dex */
public interface LoadBalanceExceptionChecker extends Extension {
    boolean shouldExceptionTriggerFailover(SQLException sQLException);
}
