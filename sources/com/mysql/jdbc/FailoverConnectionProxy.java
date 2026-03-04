package com.mysql.jdbc;

import com.mysql.jdbc.MultiHostConnectionProxy;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.sql.SQLException;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class FailoverConnectionProxy extends MultiHostConnectionProxy {
    private static final int DEFAULT_PRIMARY_HOST_INDEX = 0;
    private static Class<?>[] INTERFACES_TO_PROXY = null;
    private static final String METHOD_COMMIT = "commit";
    private static final String METHOD_ROLLBACK = "rollback";
    private static final String METHOD_SET_AUTO_COMMIT = "setAutoCommit";
    private static final String METHOD_SET_READ_ONLY = "setReadOnly";
    private static final int NO_CONNECTION_INDEX = -1;
    private int currentHostIndex;
    private boolean enableFallBackToPrimaryHost;
    private boolean explicitlyAutoCommit;
    private Boolean explicitlyReadOnly;
    private boolean failoverReadOnly;
    private long primaryHostFailTimeMillis;
    private int primaryHostIndex;
    private long queriesBeforeRetryPrimaryHost;
    private long queriesIssuedSinceFailover;
    private int retriesAllDown;
    private int secondsBeforeRetryPrimaryHost;

    public class FailoverJdbcInterfaceProxy extends MultiHostConnectionProxy.JdbcInterfaceProxy {
        public FailoverJdbcInterfaceProxy(Object obj) {
            super(obj);
        }

        @Override // com.mysql.jdbc.MultiHostConnectionProxy.JdbcInterfaceProxy, java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            boolean zStartsWith = method.getName().startsWith("execute");
            if (FailoverConnectionProxy.this.connectedToSecondaryHost() && zStartsWith) {
                FailoverConnectionProxy.this.incrementQueriesIssuedSinceFailover();
            }
            Object objInvoke = super.invoke(obj, method, objArr);
            if (FailoverConnectionProxy.this.explicitlyAutoCommit && zStartsWith && FailoverConnectionProxy.this.readyToFallBackToPrimaryHost()) {
                FailoverConnectionProxy.this.fallBackToPrimaryIfAvailable();
            }
            return objInvoke;
        }
    }

    static {
        if (!Util.isJdbc4()) {
            INTERFACES_TO_PROXY = new Class[]{MySQLConnection.class};
            return;
        }
        try {
            INTERFACES_TO_PROXY = new Class[]{Class.forName("com.mysql.jdbc.JDBC4MySQLConnection")};
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private FailoverConnectionProxy(List<String> list, Properties properties) throws SQLException {
        super(list, properties);
        this.currentHostIndex = -1;
        this.primaryHostIndex = 0;
        this.explicitlyReadOnly = null;
        this.explicitlyAutoCommit = true;
        this.enableFallBackToPrimaryHost = true;
        this.primaryHostFailTimeMillis = 0L;
        this.queriesIssuedSinceFailover = 0L;
        ConnectionPropertiesImpl connectionPropertiesImpl = new ConnectionPropertiesImpl();
        connectionPropertiesImpl.initializeProperties(properties);
        this.secondsBeforeRetryPrimaryHost = connectionPropertiesImpl.getSecondsBeforeRetryMaster();
        this.queriesBeforeRetryPrimaryHost = connectionPropertiesImpl.getQueriesBeforeRetryMaster();
        this.failoverReadOnly = connectionPropertiesImpl.getFailOverReadOnly();
        this.retriesAllDown = connectionPropertiesImpl.getRetriesAllDown();
        this.enableFallBackToPrimaryHost = this.secondsBeforeRetryPrimaryHost > 0 || this.queriesBeforeRetryPrimaryHost > 0;
        pickNewConnection();
        this.explicitlyAutoCommit = this.currentConnection.getAutoCommit();
    }

    private synchronized void connectTo(int i) throws SQLException {
        try {
            switchCurrentConnectionTo(i, createConnectionForHostIndex(i));
        } catch (SQLException e) {
            if (this.currentConnection != null) {
                StringBuilder sb = new StringBuilder("Connection to ");
                sb.append(isPrimaryHostIndex(i) ? "primary" : "secondary");
                sb.append(" host '");
                sb.append(this.hostList.get(i));
                sb.append("' failed");
                this.currentConnection.getLog().logWarn(sb.toString(), e);
            }
            throw e;
        }
    }

    public static Connection createProxyInstance(List<String> list, Properties properties) throws SQLException {
        return (Connection) Proxy.newProxyInstance(Connection.class.getClassLoader(), INTERFACES_TO_PROXY, new FailoverConnectionProxy(list, properties));
    }

    private synchronized void failOver() throws SQLException {
        failOver(this.currentHostIndex);
    }

    private int nextHost(int i, boolean z) {
        int size = (i + 1) % this.hostList.size();
        return (isPrimaryHostIndex(size) && isConnected() && !z && this.enableFallBackToPrimaryHost && !readyToFallBackToPrimaryHost()) ? nextHost(size, z) : size;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized boolean queriesBeforeRetryPrimaryHostIsMet() {
        /*
            r5 = this;
            monitor-enter(r5)
            long r0 = r5.queriesBeforeRetryPrimaryHost     // Catch: java.lang.Throwable -> L14
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L11
            long r2 = r5.queriesIssuedSinceFailover     // Catch: java.lang.Throwable -> L14
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 < 0) goto L11
            r0 = 1
            goto L12
        L11:
            r0 = 0
        L12:
            monitor-exit(r5)
            return r0
        L14:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mysql.jdbc.FailoverConnectionProxy.queriesBeforeRetryPrimaryHostIsMet():boolean");
    }

    private synchronized void resetAutoFallBackCounters() {
        this.primaryHostFailTimeMillis = System.currentTimeMillis();
        this.queriesIssuedSinceFailover = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized boolean secondsBeforeRetryPrimaryHostIsMet() {
        /*
            r5 = this;
            monitor-enter(r5)
            int r0 = r5.secondsBeforeRetryPrimaryHost     // Catch: java.lang.Throwable -> L17
            if (r0 <= 0) goto L14
            long r0 = r5.primaryHostFailTimeMillis     // Catch: java.lang.Throwable -> L17
            long r0 = com.mysql.jdbc.Util.secondsSinceMillis(r0)     // Catch: java.lang.Throwable -> L17
            int r2 = r5.secondsBeforeRetryPrimaryHost     // Catch: java.lang.Throwable -> L17
            long r2 = (long) r2
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto L14
            r0 = 1
            goto L15
        L14:
            r0 = 0
        L15:
            monitor-exit(r5)
            return r0
        L17:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mysql.jdbc.FailoverConnectionProxy.secondsBeforeRetryPrimaryHostIsMet():boolean");
    }

    private synchronized void switchCurrentConnectionTo(int i, MySQLConnection mySQLConnection) throws SQLException {
        invalidateCurrentConnection();
        boolean zIsReadOnly = false;
        if (isPrimaryHostIndex(i)) {
            Boolean bool = this.explicitlyReadOnly;
            if (bool != null) {
                zIsReadOnly = bool.booleanValue();
            }
        } else if (this.failoverReadOnly) {
            zIsReadOnly = true;
        } else {
            Boolean bool2 = this.explicitlyReadOnly;
            if (bool2 != null) {
                zIsReadOnly = bool2.booleanValue();
            } else {
                MySQLConnection mySQLConnection2 = this.currentConnection;
                if (mySQLConnection2 != null) {
                    zIsReadOnly = mySQLConnection2.isReadOnly();
                }
            }
        }
        syncSessionState(this.currentConnection, mySQLConnection, zIsReadOnly);
        this.currentConnection = mySQLConnection;
        this.currentHostIndex = i;
    }

    public synchronized boolean connectedToPrimaryHost() {
        return isPrimaryHostIndex(this.currentHostIndex);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean connectedToSecondaryHost() {
        /*
            r1 = this;
            monitor-enter(r1)
            int r0 = r1.currentHostIndex     // Catch: java.lang.Throwable -> L10
            if (r0 < 0) goto Ld
            boolean r0 = r1.isPrimaryHostIndex(r0)     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            monitor-exit(r1)
            return r0
        L10:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mysql.jdbc.FailoverConnectionProxy.connectedToSecondaryHost():boolean");
    }

    public synchronized ConnectionImpl createConnectionForHostIndex(int i) throws SQLException {
        return createConnectionForHost(this.hostList.get(i));
    }

    @Override // com.mysql.jdbc.MultiHostConnectionProxy
    public synchronized void doAbort(Executor executor) throws SQLException {
        this.currentConnection.abort(executor);
    }

    @Override // com.mysql.jdbc.MultiHostConnectionProxy
    public synchronized void doAbortInternal() throws SQLException {
        this.currentConnection.abortInternal();
    }

    @Override // com.mysql.jdbc.MultiHostConnectionProxy
    public synchronized void doClose() throws SQLException {
        this.currentConnection.close();
    }

    public synchronized void fallBackToPrimaryIfAvailable() {
        ConnectionImpl connectionImplCreateConnectionForHostIndex = null;
        try {
            connectionImplCreateConnectionForHostIndex = createConnectionForHostIndex(this.primaryHostIndex);
            switchCurrentConnectionTo(this.primaryHostIndex, connectionImplCreateConnectionForHostIndex);
        } catch (SQLException unused) {
            if (connectionImplCreateConnectionForHostIndex != null) {
                try {
                    connectionImplCreateConnectionForHostIndex.close();
                } catch (SQLException unused2) {
                }
            }
            resetAutoFallBackCounters();
        }
    }

    public synchronized void incrementQueriesIssuedSinceFailover() {
        this.queriesIssuedSinceFailover++;
    }

    @Override // com.mysql.jdbc.MultiHostConnectionProxy
    public synchronized Object invokeMore(Object obj, Method method, Object[] objArr) throws Throwable {
        Object objProxyIfReturnTypeIsJdbcInterface;
        String name = method.getName();
        Object objInvoke = null;
        if (METHOD_SET_READ_ONLY.equals(name)) {
            this.explicitlyReadOnly = (Boolean) objArr[0];
            if (this.failoverReadOnly && connectedToSecondaryHost()) {
                return null;
            }
        }
        if (this.isClosed && !allowedOnClosedConnection(method)) {
            if (!this.autoReconnect || this.closedExplicitly) {
                String str = "No operations allowed after connection closed.";
                if (this.closedReason != null) {
                    str = "No operations allowed after connection closed.  " + this.closedReason;
                }
                throw SQLError.createSQLException(str, SQLError.SQL_STATE_CONNECTION_NOT_OPEN, (ExceptionInterceptor) null);
            }
            this.currentHostIndex = -1;
            pickNewConnection();
            this.isClosed = false;
            this.closedReason = null;
        }
        try {
            objInvoke = method.invoke(this.thisAsConnection, objArr);
            objProxyIfReturnTypeIsJdbcInterface = proxyIfReturnTypeIsJdbcInterface(method.getReturnType(), objInvoke);
        } catch (InvocationTargetException e) {
            dealWithInvocationException(e);
            objProxyIfReturnTypeIsJdbcInterface = objInvoke;
        }
        if (METHOD_SET_AUTO_COMMIT.equals(name)) {
            this.explicitlyAutoCommit = ((Boolean) objArr[0]).booleanValue();
        }
        if ((this.explicitlyAutoCommit || METHOD_COMMIT.equals(name) || METHOD_ROLLBACK.equals(name)) && readyToFallBackToPrimaryHost()) {
            fallBackToPrimaryIfAvailable();
        }
        return objProxyIfReturnTypeIsJdbcInterface;
    }

    public synchronized boolean isConnected() {
        return this.currentHostIndex != -1;
    }

    @Override // com.mysql.jdbc.MultiHostConnectionProxy
    public boolean isMasterConnection() {
        return connectedToPrimaryHost();
    }

    public synchronized boolean isPrimaryHostIndex(int i) {
        return i == this.primaryHostIndex;
    }

    @Override // com.mysql.jdbc.MultiHostConnectionProxy
    public synchronized void pickNewConnection() throws SQLException {
        if (this.isClosed && this.closedExplicitly) {
            return;
        }
        if (!isConnected() || readyToFallBackToPrimaryHost()) {
            try {
                connectTo(this.primaryHostIndex);
            } catch (SQLException unused) {
                resetAutoFallBackCounters();
                failOver(this.primaryHostIndex);
            }
        } else {
            failOver();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean readyToFallBackToPrimaryHost() {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.enableFallBackToPrimaryHost     // Catch: java.lang.Throwable -> L1c
            if (r0 == 0) goto L19
            boolean r0 = r1.connectedToSecondaryHost()     // Catch: java.lang.Throwable -> L1c
            if (r0 == 0) goto L19
            boolean r0 = r1.secondsBeforeRetryPrimaryHostIsMet()     // Catch: java.lang.Throwable -> L1c
            if (r0 != 0) goto L17
            boolean r0 = r1.queriesBeforeRetryPrimaryHostIsMet()     // Catch: java.lang.Throwable -> L1c
            if (r0 == 0) goto L19
        L17:
            r0 = 1
            goto L1a
        L19:
            r0 = 0
        L1a:
            monitor-exit(r1)
            return r0
        L1c:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mysql.jdbc.FailoverConnectionProxy.readyToFallBackToPrimaryHost():boolean");
    }

    @Override // com.mysql.jdbc.MultiHostConnectionProxy
    public boolean shouldExceptionTriggerConnectionSwitch(Throwable th) {
        if (!(th instanceof SQLException)) {
            return false;
        }
        String sQLState = ((SQLException) th).getSQLState();
        return (sQLState != null && sQLState.startsWith("08")) || (th instanceof CommunicationsException);
    }

    @Override // com.mysql.jdbc.MultiHostConnectionProxy
    public MultiHostConnectionProxy.JdbcInterfaceProxy getNewJdbcInterfaceProxy(Object obj) {
        return new FailoverJdbcInterfaceProxy(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002d A[Catch: SQLException -> 0x0025, all -> 0x0064, TryCatch #1 {SQLException -> 0x0025, blocks: (B:12:0x001c, B:19:0x0028, B:21:0x002d, B:23:0x0033), top: B:51:0x001c, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized void failOver(int r10) throws java.sql.SQLException {
        /*
            r9 = this;
            monitor-enter(r9)
            int r0 = r9.currentHostIndex     // Catch: java.lang.Throwable -> L64
            r1 = 0
            int r10 = r9.nextHost(r10, r1)     // Catch: java.lang.Throwable -> L64
            r2 = 0
            r3 = -1
            r4 = 1
            if (r0 == r3) goto L16
            boolean r0 = r9.isPrimaryHostIndex(r0)     // Catch: java.lang.Throwable -> L64
            if (r0 == 0) goto L14
            goto L16
        L14:
            r0 = 0
            goto L17
        L16:
            r0 = 1
        L17:
            r3 = r10
            r5 = 0
            r6 = 0
        L1a:
            if (r0 != 0) goto L27
            boolean r0 = r9.isPrimaryHostIndex(r3)     // Catch: java.sql.SQLException -> L25 java.lang.Throwable -> L64
            if (r0 == 0) goto L23
            goto L27
        L23:
            r0 = 0
            goto L28
        L25:
            r2 = move-exception
            goto L38
        L27:
            r0 = 1
        L28:
            r9.connectTo(r3)     // Catch: java.sql.SQLException -> L25 java.lang.Throwable -> L64
            if (r0 == 0) goto L36
            boolean r7 = r9.connectedToSecondaryHost()     // Catch: java.sql.SQLException -> L25 java.lang.Throwable -> L64
            if (r7 == 0) goto L36
            r9.resetAutoFallBackCounters()     // Catch: java.sql.SQLException -> L25 java.lang.Throwable -> L64
        L36:
            r6 = 1
            goto L58
        L38:
            boolean r7 = r9.shouldExceptionTriggerConnectionSwitch(r2)     // Catch: java.lang.Throwable -> L64
            if (r7 == 0) goto L63
            if (r5 <= 0) goto L42
            r7 = 1
            goto L43
        L42:
            r7 = 0
        L43:
            int r7 = r9.nextHost(r3, r7)     // Catch: java.lang.Throwable -> L64
            if (r7 != r10) goto L57
            int r3 = r9.nextHost(r3, r4)     // Catch: java.lang.Throwable -> L64
            if (r7 != r3) goto L58
            int r5 = r5 + 1
            r7 = 250(0xfa, double:1.235E-321)
            java.lang.Thread.sleep(r7)     // Catch: java.lang.InterruptedException -> L58 java.lang.Throwable -> L64
            goto L58
        L57:
            r3 = r7
        L58:
            int r7 = r9.retriesAllDown     // Catch: java.lang.Throwable -> L64
            if (r5 >= r7) goto L5e
            if (r6 == 0) goto L1a
        L5e:
            if (r6 == 0) goto L62
            monitor-exit(r9)
            return
        L62:
            throw r2     // Catch: java.lang.Throwable -> L64
        L63:
            throw r2     // Catch: java.lang.Throwable -> L64
        L64:
            r10 = move-exception
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mysql.jdbc.FailoverConnectionProxy.failOver(int):void");
    }
}
