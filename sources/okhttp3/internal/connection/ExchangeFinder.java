package okhttp3.internal.connection;

import java.io.IOException;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RouteSelector;
import okhttp3.internal.http.ExchangeCodec;
import p039IL.C0074;
import p039IL.C0143ill;
import p039IL.ILL;
import p039IL.LL1IL;
import p039IL.lLi1LL;
import p039IL.llliI;

/* loaded from: classes.dex */
public final class ExchangeFinder {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    private final lLi1LL address;
    private final ILL call;
    private RealConnection connectingConnection;
    private final RealConnectionPool connectionPool;
    private final llliI eventListener;
    private boolean hasStreamFailure;
    private C0143ill nextRouteToTry;
    private RouteSelector.Selection routeSelection;
    private final RouteSelector routeSelector;
    private final Transmitter transmitter;

    public ExchangeFinder(Transmitter transmitter, RealConnectionPool realConnectionPool, lLi1LL lli1ll, ILL ill, llliI lllii) {
        this.transmitter = transmitter;
        this.connectionPool = realConnectionPool;
        this.address = lli1ll;
        this.call = ill;
        this.eventListener = lllii;
        this.routeSelector = new RouteSelector(lli1ll, realConnectionPool.routeDatabase, ill, lllii);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private okhttp3.internal.connection.RealConnection findConnection(int r19, int r20, int r21, int r22, boolean r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.ExchangeFinder.findConnection(int, int, int, int, boolean):okhttp3.internal.connection.RealConnection");
    }

    private RealConnection findHealthyConnection(int i, int i2, int i3, int i4, boolean z, boolean z2) throws Throwable {
        while (true) {
            RealConnection realConnectionFindConnection = findConnection(i, i2, i3, i4, z);
            synchronized (this.connectionPool) {
                if (realConnectionFindConnection.successCount == 0 && !realConnectionFindConnection.isMultiplexed()) {
                    return realConnectionFindConnection;
                }
                if (realConnectionFindConnection.isHealthy(z2)) {
                    return realConnectionFindConnection;
                }
                realConnectionFindConnection.noNewExchanges();
            }
        }
    }

    private boolean retryCurrentRoute() {
        RealConnection realConnection = this.transmitter.connection;
        return realConnection != null && realConnection.routeFailureCount == 0 && Util.sameConnection(realConnection.route().IL1Iii().m2160Ll1(), this.address.m2160Ll1());
    }

    public RealConnection connectingConnection() {
        return this.connectingConnection;
    }

    public ExchangeCodec find(C0074 c0074, LL1IL.IL1Iii iL1Iii, boolean z) {
        try {
            return findHealthyConnection(iL1Iii.connectTimeoutMillis(), iL1Iii.readTimeoutMillis(), iL1Iii.writeTimeoutMillis(), c0074.I11li1(), c0074.m2177LlLLL(), z).newCodec(c0074, iL1Iii);
        } catch (IOException e) {
            trackFailure();
            throw new RouteException(e);
        } catch (RouteException e2) {
            trackFailure();
            throw e2;
        }
    }

    public boolean hasRouteToTry() {
        synchronized (this.connectionPool) {
            boolean z = true;
            if (this.nextRouteToTry != null) {
                return true;
            }
            if (retryCurrentRoute()) {
                this.nextRouteToTry = this.transmitter.connection.route();
                return true;
            }
            RouteSelector.Selection selection = this.routeSelection;
            if ((selection == null || !selection.hasNext()) && !this.routeSelector.hasNext()) {
                z = false;
            }
            return z;
        }
    }

    public boolean hasStreamFailure() {
        boolean z;
        synchronized (this.connectionPool) {
            z = this.hasStreamFailure;
        }
        return z;
    }

    public void trackFailure() {
        synchronized (this.connectionPool) {
            this.hasStreamFailure = true;
        }
    }
}
