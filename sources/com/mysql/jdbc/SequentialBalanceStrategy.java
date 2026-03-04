package com.mysql.jdbc;

import java.sql.SQLException;
import java.util.Properties;

/* loaded from: classes.dex */
public class SequentialBalanceStrategy implements BalanceStrategy {
    private int currentHostIndex = -1;

    @Override // com.mysql.jdbc.Extension
    public void destroy() {
    }

    @Override // com.mysql.jdbc.Extension
    public void init(Connection connection, Properties properties) throws SQLException {
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0099 A[SYNTHETIC] */
    @Override // com.mysql.jdbc.BalanceStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.mysql.jdbc.ConnectionImpl pickConnection(com.mysql.jdbc.LoadBalancedConnectionProxy r16, java.util.List<java.lang.String> r17, java.util.Map<java.lang.String, com.mysql.jdbc.ConnectionImpl> r18, long[] r19, int r20) throws java.sql.SQLException, java.lang.InterruptedException {
        /*
            r15 = this;
            r1 = r15
            r2 = r16
            r3 = r17
            int r4 = r17.size()
            java.util.Map r0 = r16.getGlobalBlacklist()
            r5 = 0
            r6 = r0
            r0 = r5
        L10:
            if (r20 <= 0) goto Lc4
            r7 = 250(0xfa, double:1.235E-321)
            r9 = 0
            r10 = 1
            if (r4 != r10) goto L1c
            r1.currentHostIndex = r9
            goto L99
        L1c:
            int r11 = r1.currentHostIndex
            r12 = -1
            if (r11 != r12) goto L64
            double r10 = java.lang.Math.random()
            double r13 = (double) r4
            double r10 = r10 * r13
            double r10 = java.lang.Math.floor(r10)
            int r10 = (int) r10
            r11 = r10
        L2e:
            if (r11 >= r4) goto L40
            java.lang.Object r13 = r3.get(r11)
            boolean r13 = r6.containsKey(r13)
            if (r13 != 0) goto L3d
            r1.currentHostIndex = r11
            goto L40
        L3d:
            int r11 = r11 + 1
            goto L2e
        L40:
            int r11 = r1.currentHostIndex
            if (r11 != r12) goto L56
        L44:
            if (r9 >= r10) goto L56
            java.lang.Object r11 = r3.get(r9)
            boolean r11 = r6.containsKey(r11)
            if (r11 != 0) goto L53
            r1.currentHostIndex = r9
            goto L56
        L53:
            int r9 = r9 + 1
            goto L44
        L56:
            int r9 = r1.currentHostIndex
            if (r9 != r12) goto L99
            java.util.Map r6 = r16.getGlobalBlacklist()
            java.lang.Thread.sleep(r7)     // Catch: java.lang.InterruptedException -> L62
            goto L10
        L62:
            goto L10
        L64:
            int r11 = r11 + 1
            if (r11 >= r4) goto L76
            java.lang.Object r12 = r3.get(r11)
            boolean r12 = r6.containsKey(r12)
            if (r12 != 0) goto L64
            r1.currentHostIndex = r11
            r11 = 1
            goto L77
        L76:
            r11 = 0
        L77:
            if (r11 != 0) goto L8d
        L79:
            int r12 = r1.currentHostIndex
            if (r9 >= r12) goto L8d
            java.lang.Object r12 = r3.get(r9)
            boolean r12 = r6.containsKey(r12)
            if (r12 != 0) goto L8a
            r1.currentHostIndex = r9
            goto L8e
        L8a:
            int r9 = r9 + 1
            goto L79
        L8d:
            r10 = r11
        L8e:
            if (r10 != 0) goto L99
            java.util.Map r6 = r16.getGlobalBlacklist()
            java.lang.Thread.sleep(r7)     // Catch: java.lang.InterruptedException -> L62
            goto L10
        L99:
            int r0 = r1.currentHostIndex
            java.lang.Object r0 = r3.get(r0)
            r9 = r0
            java.lang.String r9 = (java.lang.String) r9
            r10 = r18
            java.lang.Object r0 = r10.get(r9)
            com.mysql.jdbc.ConnectionImpl r0 = (com.mysql.jdbc.ConnectionImpl) r0
            if (r0 != 0) goto Lc3
            com.mysql.jdbc.ConnectionImpl r0 = r2.createConnectionForHost(r9)     // Catch: java.sql.SQLException -> Lb1
            goto Lc3
        Lb1:
            r0 = move-exception
            r11 = r0
            boolean r0 = r2.shouldExceptionTriggerConnectionSwitch(r11)
            if (r0 == 0) goto Lc2
            r2.addToGlobalBlacklist(r9)
            java.lang.Thread.sleep(r7)     // Catch: java.lang.InterruptedException -> Lbf
        Lbf:
            r0 = r11
            goto L10
        Lc2:
            throw r11
        Lc3:
            return r0
        Lc4:
            if (r0 != 0) goto Lc7
            return r5
        Lc7:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mysql.jdbc.SequentialBalanceStrategy.pickConnection(com.mysql.jdbc.LoadBalancedConnectionProxy, java.util.List, java.util.Map, long[], int):com.mysql.jdbc.ConnectionImpl");
    }
}
