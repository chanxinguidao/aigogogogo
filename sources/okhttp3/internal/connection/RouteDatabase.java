package okhttp3.internal.connection;

import java.util.LinkedHashSet;
import java.util.Set;
import p039IL.C0143ill;

/* loaded from: classes.dex */
public final class RouteDatabase {
    private final Set<C0143ill> failedRoutes = new LinkedHashSet();

    public synchronized void connected(C0143ill c0143ill) {
        this.failedRoutes.remove(c0143ill);
    }

    public synchronized void failed(C0143ill c0143ill) {
        this.failedRoutes.add(c0143ill);
    }

    public synchronized boolean shouldPostpone(C0143ill c0143ill) {
        return this.failedRoutes.contains(c0143ill);
    }
}
