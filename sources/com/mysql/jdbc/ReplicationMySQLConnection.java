package com.mysql.jdbc;

import java.sql.SQLException;
import java.util.Properties;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class ReplicationMySQLConnection extends MultiHostMySQLConnection implements ReplicationConnection {
    public ReplicationMySQLConnection(MultiHostConnectionProxy multiHostConnectionProxy) {
        super(multiHostConnectionProxy);
    }

    private Connection getValidatedMasterConnection() {
        LoadBalancedConnection loadBalancedConnection = getThisAsProxy().masterConnection;
        if (loadBalancedConnection != null) {
            try {
                if (!loadBalancedConnection.isClosed()) {
                    return loadBalancedConnection;
                }
            } catch (SQLException unused) {
                return null;
            }
        }
        return null;
    }

    private Connection getValidatedSlavesConnection() {
        LoadBalancedConnection loadBalancedConnection = getThisAsProxy().slavesConnection;
        if (loadBalancedConnection != null) {
            try {
                if (!loadBalancedConnection.isClosed()) {
                    return loadBalancedConnection;
                }
            } catch (SQLException unused) {
                return null;
            }
        }
        return null;
    }

    @Override // com.mysql.jdbc.MultiHostMySQLConnection, com.mysql.jdbc.Connection
    public void abort(Executor executor) throws SQLException {
        getThisAsProxy().doAbort(executor);
    }

    @Override // com.mysql.jdbc.MultiHostMySQLConnection, com.mysql.jdbc.Connection
    public void abortInternal() throws SQLException {
        getThisAsProxy().doAbortInternal();
    }

    @Override // com.mysql.jdbc.ReplicationConnection
    public void addSlaveHost(String str) throws SQLException {
        getThisAsProxy().addSlaveHost(str);
    }

    @Override // com.mysql.jdbc.MultiHostMySQLConnection, com.mysql.jdbc.Connection
    public synchronized void changeUser(String str, String str2) throws SQLException {
        Connection validatedMasterConnection = getValidatedMasterConnection();
        if (validatedMasterConnection != null) {
            validatedMasterConnection.changeUser(str, str2);
        }
        Connection validatedSlavesConnection = getValidatedSlavesConnection();
        if (validatedSlavesConnection != null) {
            validatedSlavesConnection.changeUser(str, str2);
        }
    }

    @Override // com.mysql.jdbc.MultiHostMySQLConnection, com.mysql.jdbc.MySQLConnection
    public MySQLConnection getActiveMySQLConnection() {
        return (MySQLConnection) getCurrentConnection();
    }

    @Override // com.mysql.jdbc.MultiHostMySQLConnection, com.mysql.jdbc.ConnectionProperties
    public boolean getAllowMasterDownConnections() {
        return getThisAsProxy().allowMasterDownConnections;
    }

    @Override // com.mysql.jdbc.ReplicationConnection
    public long getConnectionGroupId() {
        return getThisAsProxy().getConnectionGroupId();
    }

    @Override // com.mysql.jdbc.ReplicationConnection
    public synchronized Connection getCurrentConnection() {
        return getThisAsProxy().getCurrentConnection();
    }

    @Override // com.mysql.jdbc.ReplicationConnection
    public synchronized Connection getMasterConnection() {
        return getThisAsProxy().getMasterConnection();
    }

    @Override // com.mysql.jdbc.MultiHostMySQLConnection, com.mysql.jdbc.MySQLConnection, com.mysql.jdbc.Connection
    public Properties getProperties() {
        Properties properties = new Properties();
        Connection validatedMasterConnection = getValidatedMasterConnection();
        if (validatedMasterConnection != null) {
            properties.putAll(validatedMasterConnection.getProperties());
        }
        Connection validatedSlavesConnection = getValidatedSlavesConnection();
        if (validatedSlavesConnection != null) {
            properties.putAll(validatedSlavesConnection.getProperties());
        }
        return properties;
    }

    @Override // com.mysql.jdbc.MultiHostMySQLConnection, com.mysql.jdbc.ConnectionProperties
    public boolean getReplicationEnableJMX() {
        return getThisAsProxy().enableJMX;
    }

    @Override // com.mysql.jdbc.ReplicationConnection
    public synchronized Connection getSlavesConnection() {
        return getThisAsProxy().getSlavesConnection();
    }

    @Override // com.mysql.jdbc.MultiHostMySQLConnection, com.mysql.jdbc.Connection
    public boolean hasSameProperties(Connection connection) {
        Connection validatedMasterConnection = getValidatedMasterConnection();
        Connection validatedSlavesConnection = getValidatedSlavesConnection();
        if (validatedMasterConnection == null && validatedSlavesConnection == null) {
            return false;
        }
        if (validatedMasterConnection == null || validatedMasterConnection.hasSameProperties(connection)) {
            return validatedSlavesConnection == null || validatedSlavesConnection.hasSameProperties(connection);
        }
        return false;
    }

    @Override // com.mysql.jdbc.ReplicationConnection
    public boolean isHostMaster(String str) {
        return getThisAsProxy().isHostMaster(str);
    }

    @Override // com.mysql.jdbc.ReplicationConnection
    public boolean isHostSlave(String str) {
        return getThisAsProxy().isHostSlave(str);
    }

    @Override // com.mysql.jdbc.MultiHostMySQLConnection, com.mysql.jdbc.MySQLConnection, java.sql.Connection
    public boolean isReadOnly() throws SQLException {
        return getThisAsProxy().isReadOnly();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001a A[Catch: all -> 0x000b, SQLException -> 0x001e, TRY_LEAVE, TryCatch #0 {SQLException -> 0x001e, blocks: (B:12:0x0014, B:14:0x001a), top: B:25:0x0014, outer: #2 }] */
    @Override // com.mysql.jdbc.MultiHostMySQLConnection, com.mysql.jdbc.Connection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void ping() throws java.sql.SQLException {
        /*
            r2 = this;
            monitor-enter(r2)
            com.mysql.jdbc.Connection r0 = r2.getValidatedMasterConnection()     // Catch: java.lang.Throwable -> Lb java.sql.SQLException -> Ld
            if (r0 == 0) goto L14
            r0.ping()     // Catch: java.lang.Throwable -> Lb java.sql.SQLException -> Ld
            goto L14
        Lb:
            r0 = move-exception
            goto L29
        Ld:
            r0 = move-exception
            boolean r1 = r2.isMasterConnection()     // Catch: java.lang.Throwable -> Lb
            if (r1 != 0) goto L28
        L14:
            com.mysql.jdbc.Connection r0 = r2.getValidatedSlavesConnection()     // Catch: java.lang.Throwable -> Lb java.sql.SQLException -> L1e
            if (r0 == 0) goto L25
            r0.ping()     // Catch: java.lang.Throwable -> Lb java.sql.SQLException -> L1e
            goto L25
        L1e:
            r0 = move-exception
            boolean r1 = r2.isMasterConnection()     // Catch: java.lang.Throwable -> Lb
            if (r1 == 0) goto L27
        L25:
            monitor-exit(r2)
            return
        L27:
            throw r0     // Catch: java.lang.Throwable -> Lb
        L28:
            throw r0     // Catch: java.lang.Throwable -> Lb
        L29:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mysql.jdbc.ReplicationMySQLConnection.ping():void");
    }

    @Override // com.mysql.jdbc.ReplicationConnection
    public void promoteSlaveToMaster(String str) throws SQLException {
        getThisAsProxy().promoteSlaveToMaster(str);
    }

    @Override // com.mysql.jdbc.ReplicationConnection
    public void removeMasterHost(String str) throws SQLException {
        getThisAsProxy().removeMasterHost(str);
    }

    @Override // com.mysql.jdbc.ReplicationConnection
    public void removeSlave(String str) throws SQLException {
        getThisAsProxy().removeSlave(str);
    }

    @Override // com.mysql.jdbc.MultiHostMySQLConnection, com.mysql.jdbc.ConnectionProperties
    public void setAllowMasterDownConnections(boolean z) {
        getThisAsProxy().allowMasterDownConnections = z;
    }

    @Override // com.mysql.jdbc.MultiHostMySQLConnection, com.mysql.jdbc.MySQLConnection, com.mysql.jdbc.Connection
    public void setProxy(MySQLConnection mySQLConnection) {
        getThisAsProxy().setProxy(mySQLConnection);
    }

    @Override // com.mysql.jdbc.MultiHostMySQLConnection, java.sql.Connection
    public void setReadOnly(boolean z) throws SQLException {
        getThisAsProxy().setReadOnly(z);
    }

    @Override // com.mysql.jdbc.MultiHostMySQLConnection, com.mysql.jdbc.ConnectionProperties
    public void setReplicationEnableJMX(boolean z) {
        getThisAsProxy().enableJMX = z;
    }

    @Override // com.mysql.jdbc.MultiHostMySQLConnection, com.mysql.jdbc.Connection
    public synchronized void setStatementComment(String str) {
        Connection validatedMasterConnection = getValidatedMasterConnection();
        if (validatedMasterConnection != null) {
            validatedMasterConnection.setStatementComment(str);
        }
        Connection validatedSlavesConnection = getValidatedSlavesConnection();
        if (validatedSlavesConnection != null) {
            validatedSlavesConnection.setStatementComment(str);
        }
    }

    @Override // com.mysql.jdbc.MultiHostMySQLConnection
    public ReplicationConnectionProxy getThisAsProxy() {
        return (ReplicationConnectionProxy) super.getThisAsProxy();
    }

    @Override // com.mysql.jdbc.ReplicationConnection
    public void removeMasterHost(String str, boolean z) throws SQLException {
        getThisAsProxy().removeMasterHost(str, z);
    }

    @Override // com.mysql.jdbc.ReplicationConnection
    public void removeSlave(String str, boolean z) throws SQLException {
        getThisAsProxy().removeSlave(str, z);
    }
}
