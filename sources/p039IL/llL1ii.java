package p039IL;

import java.util.concurrent.TimeUnit;
import okhttp3.internal.connection.RealConnectionPool;

/* compiled from: ConnectionPool.java */
/* renamed from: I丨L.ll丨L1ii, reason: invalid class name */
/* loaded from: classes.dex */
public final class llL1ii {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final RealConnectionPool f3789IL1Iii;

    public llL1ii() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    public llL1ii(int i, long j, TimeUnit timeUnit) {
        this.f3789IL1Iii = new RealConnectionPool(i, j, timeUnit);
    }
}
