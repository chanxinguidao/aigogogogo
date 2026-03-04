package p043lLi1LL.I1I.p050il;

import com.mysql.jdbc.MysqlErrorNumbers;

/* compiled from: InvalidHandshakeException.java */
/* renamed from: l丨Li1LL.I1I.丨il.iI丨LLL1, reason: invalid class name */
/* loaded from: classes.dex */
public class iILLL1 extends I1I {
    private static final long serialVersionUID = -1426533877490484964L;

    public iILLL1() {
        super(MysqlErrorNumbers.ER_NO);
    }

    public iILLL1(String str, Throwable th) {
        super(MysqlErrorNumbers.ER_NO, str, th);
    }

    public iILLL1(String str) {
        super(MysqlErrorNumbers.ER_NO, str);
    }

    public iILLL1(Throwable th) {
        super(MysqlErrorNumbers.ER_NO, th);
    }
}
