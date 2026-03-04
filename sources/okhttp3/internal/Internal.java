package okhttp3.internal;

import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealConnectionPool;
import p039IL.C0074;
import p039IL.IIi;
import p039IL.ILL;
import p039IL.L1l;
import p039IL.LlLLL;
import p039IL.lIlii;
import p039IL.lLi1LL;
import p039IL.llL1ii;

/* loaded from: classes.dex */
public abstract class Internal {
    public static Internal instance;

    public static void initializeInstanceForTests() {
        new C0074();
    }

    public abstract void addLenient(LlLLL.IL1Iii iL1Iii, String str);

    public abstract void addLenient(LlLLL.IL1Iii iL1Iii, String str, String str2);

    public abstract void apply(lIlii lilii, SSLSocket sSLSocket, boolean z);

    public abstract int code(IIi.IL1Iii iL1Iii);

    public abstract boolean equalsNonHost(lLi1LL lli1ll, lLi1LL lli1ll2);

    @Nullable
    public abstract Exchange exchange(IIi iIi);

    public abstract void initExchange(IIi.IL1Iii iL1Iii, Exchange exchange);

    public abstract ILL newWebSocketCall(C0074 c0074, L1l l1l);

    public abstract RealConnectionPool realConnectionPool(llL1ii lll1ii);
}
