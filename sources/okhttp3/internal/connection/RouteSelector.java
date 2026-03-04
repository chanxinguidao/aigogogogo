package okhttp3.internal.connection;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import okhttp3.internal.Util;
import p039IL.C0143ill;
import p039IL.C0144lIII;
import p039IL.ILL;
import p039IL.lLi1LL;
import p039IL.llliI;

/* loaded from: classes.dex */
public final class RouteSelector {
    private final lLi1LL address;
    private final ILL call;
    private final llliI eventListener;
    private int nextProxyIndex;
    private final RouteDatabase routeDatabase;
    private List<Proxy> proxies = Collections.emptyList();
    private List<InetSocketAddress> inetSocketAddresses = Collections.emptyList();
    private final List<C0143ill> postponedRoutes = new ArrayList();

    public static final class Selection {
        private int nextRouteIndex = 0;
        private final List<C0143ill> routes;

        public Selection(List<C0143ill> list) {
            this.routes = list;
        }

        public List<C0143ill> getAll() {
            return new ArrayList(this.routes);
        }

        public boolean hasNext() {
            return this.nextRouteIndex < this.routes.size();
        }

        public C0143ill next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            List<C0143ill> list = this.routes;
            int i = this.nextRouteIndex;
            this.nextRouteIndex = i + 1;
            return list.get(i);
        }
    }

    public RouteSelector(lLi1LL lli1ll, RouteDatabase routeDatabase, ILL ill, llliI lllii) {
        this.address = lli1ll;
        this.routeDatabase = routeDatabase;
        this.call = ill;
        this.eventListener = lllii;
        resetNextProxy(lli1ll.m2160Ll1(), lli1ll.m2162iILLL1());
    }

    public static String getHostString(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        return address == null ? inetSocketAddress.getHostName() : address.getHostAddress();
    }

    private boolean hasNextProxy() {
        return this.nextProxyIndex < this.proxies.size();
    }

    private Proxy nextProxy() throws IOException {
        if (hasNextProxy()) {
            List<Proxy> list = this.proxies;
            int i = this.nextProxyIndex;
            this.nextProxyIndex = i + 1;
            Proxy proxy = list.get(i);
            resetNextInetSocketAddress(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.address.m2160Ll1().m2119lIiI() + "; exhausted proxy configurations: " + this.proxies);
    }

    private void resetNextInetSocketAddress(Proxy proxy) throws IOException {
        String strM2119lIiI;
        int iM2126l;
        this.inetSocketAddresses = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            strM2119lIiI = this.address.m2160Ll1().m2119lIiI();
            iM2126l = this.address.m2160Ll1().m2126l();
        } else {
            SocketAddress socketAddressAddress = proxy.address();
            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass());
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
            strM2119lIiI = getHostString(inetSocketAddress);
            iM2126l = inetSocketAddress.getPort();
        }
        if (iM2126l < 1 || iM2126l > 65535) {
            throw new SocketException("No route to " + strM2119lIiI + ":" + iM2126l + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            this.inetSocketAddresses.add(InetSocketAddress.createUnresolved(strM2119lIiI, iM2126l));
            return;
        }
        this.eventListener.m2156il(this.call, strM2119lIiI);
        List<InetAddress> listIL1Iii = this.address.I1I().IL1Iii(strM2119lIiI);
        if (listIL1Iii.isEmpty()) {
            throw new UnknownHostException(this.address.I1I() + " returned no addresses for " + strM2119lIiI);
        }
        this.eventListener.m2150L11I(this.call, strM2119lIiI, listIL1Iii);
        int size = listIL1Iii.size();
        for (int i = 0; i < size; i++) {
            this.inetSocketAddresses.add(new InetSocketAddress(listIL1Iii.get(i), iM2126l));
        }
    }

    private void resetNextProxy(C0144lIII c0144lIII, Proxy proxy) {
        if (proxy != null) {
            this.proxies = Collections.singletonList(proxy);
        } else {
            List<Proxy> listSelect = this.address.m2161L11I().select(c0144lIII.m2127LLlI1());
            this.proxies = (listSelect == null || listSelect.isEmpty()) ? Util.immutableList(Proxy.NO_PROXY) : Util.immutableList(listSelect);
        }
        this.nextProxyIndex = 0;
    }

    public boolean hasNext() {
        return hasNextProxy() || !this.postponedRoutes.isEmpty();
    }

    public Selection next() throws IOException {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (hasNextProxy()) {
            Proxy proxyNextProxy = nextProxy();
            int size = this.inetSocketAddresses.size();
            for (int i = 0; i < size; i++) {
                C0143ill c0143ill = new C0143ill(this.address, proxyNextProxy, this.inetSocketAddresses.get(i));
                if (this.routeDatabase.shouldPostpone(c0143ill)) {
                    this.postponedRoutes.add(c0143ill);
                } else {
                    arrayList.add(c0143ill);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.addAll(this.postponedRoutes);
            this.postponedRoutes.clear();
        }
        return new Selection(arrayList);
    }
}
