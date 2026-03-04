package com.mysql.jdbc;

import java.sql.SQLException;
import java.util.Properties;

/* loaded from: classes.dex */
public interface ConnectionPropertiesTransform {
    Properties transformProperties(Properties properties) throws SQLException;
}
