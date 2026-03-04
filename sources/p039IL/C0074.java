package p039IL;

import java.net.Proxy;
import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.internal.Internal;
import okhttp3.internal.Util;
import okhttp3.internal.cache.InternalCache;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealConnectionPool;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.proxy.NullProxySelector;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.OkHostnameVerifier;
import p039IL.IIi;
import p039IL.ILL;
import p039IL.LlLLL;
import p039IL.llliI;

/* compiled from: OkHttpClient.java */
/* renamed from: I丨L.丨丨, reason: contains not printable characters */
/* loaded from: classes.dex */
public class C0074 implements Cloneable, ILL.IL1Iii {

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static final List<llI> f1243L111 = Util.immutableList(llI.HTTP_2, llI.HTTP_1_1);

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public static final List<lIlii> f1244LLlI1 = Util.immutableList(lIlii.f1220iILLL1, lIlii.f1219IiL);
    public final boolean I11L;
    public final I11L I11li1;

    /* renamed from: I1I, reason: collision with root package name */
    @Nullable
    public final Proxy f3815I1I;

    @Nullable
    public final L11I ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public final I11li1 f3816ILil;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public final SSLSocketFactory f1245ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public final List<lIlii> f3817Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final List<llI> f1246IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final llliI.ILil f1247IiL;
    public final int LL1IL;
    public final CertificateChainCleaner Lil;
    public final HostnameVerifier LlLI1;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    @Nullable
    public final InternalCache f1248Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final ProxySelector f1249L11I;

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public final int f1250LlLLL;
    public final IiL iIi1;
    public final llL1ii iIlLiL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final List<LL1IL> f1251iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public final SocketFactory f1252lIiI;

    /* renamed from: lI丨II, reason: contains not printable characters */
    public final int f1253lIII;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public final IiL f1254lIlii;
    public final boolean llliI;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public final lIiI f1255llL1ii;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final List<LL1IL> f1256lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public final iIlLiL f1257il;

    /* renamed from: 丨lL, reason: contains not printable characters */
    public final boolean f1258lL;

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public final int f1259l;

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final int f12601;

    /* compiled from: OkHttpClient.java */
    /* renamed from: I丨L.丨丨$IL1Iii */
    public class IL1Iii extends Internal {
        @Override // okhttp3.internal.Internal
        public void addLenient(LlLLL.IL1Iii iL1Iii, String str) {
            iL1Iii.I1I(str);
        }

        @Override // okhttp3.internal.Internal
        public void apply(lIlii lilii, SSLSocket sSLSocket, boolean z) {
            lilii.IL1Iii(sSLSocket, z);
        }

        @Override // okhttp3.internal.Internal
        public int code(IIi.IL1Iii iL1Iii) {
            return iL1Iii.f3722I1I;
        }

        @Override // okhttp3.internal.Internal
        public boolean equalsNonHost(lLi1LL lli1ll, lLi1LL lli1ll2) {
            return lli1ll.m2158IL(lli1ll2);
        }

        @Override // okhttp3.internal.Internal
        @Nullable
        public Exchange exchange(IIi iIi) {
            return iIi.f1163ILl;
        }

        @Override // okhttp3.internal.Internal
        public void initExchange(IIi.IL1Iii iL1Iii, Exchange exchange) {
            iL1Iii.ILL(exchange);
        }

        @Override // okhttp3.internal.Internal
        public ILL newWebSocketCall(C0074 c0074, L1l l1l) {
            return l1IIi1.m2106IL(c0074, l1l, true);
        }

        @Override // okhttp3.internal.Internal
        public RealConnectionPool realConnectionPool(llL1ii lll1ii) {
            return lll1ii.f3789IL1Iii;
        }

        @Override // okhttp3.internal.Internal
        public void addLenient(LlLLL.IL1Iii iL1Iii, String str, String str2) {
            iL1Iii.m2096IL(str, str2);
        }
    }

    static {
        Internal.instance = new IL1Iii();
    }

    public C0074() {
        this(new ILil());
    }

    public static SSLSocketFactory iIlLiL(X509TrustManager x509TrustManager) throws KeyManagementException {
        try {
            SSLContext sSLContext = Platform.get().getSSLContext();
            sSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
            return sSLContext.getSocketFactory();
        } catch (GeneralSecurityException e) {
            throw new AssertionError("No System TLS", e);
        }
    }

    @Nullable
    public Proxy I11L() {
        return this.f3815I1I;
    }

    public int I11li1() {
        return this.LL1IL;
    }

    public int I1I() {
        return this.f1259l;
    }

    @Override // I丨L.ILL.IL1Iii
    public ILL IL1Iii(L1l l1l) {
        return l1IIi1.m2106IL(this, l1l, false);
    }

    public I11L ILL() {
        return this.I11li1;
    }

    public IiL ILil() {
        return this.iIi1;
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m2172ILl() {
        return this.f1258lL;
    }

    public int Ilil() {
        return this.f12601;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public lIiI m2173IL() {
        return this.f1255llL1ii;
    }

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public int m2174L111() {
        return this.f1253lIII;
    }

    public SSLSocketFactory LL1IL() {
        return this.f1245ILl;
    }

    public HostnameVerifier Lil() {
        return this.LlLI1;
    }

    public List<LL1IL> LlLI1() {
        return this.f1256lLi1LL;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public llliI.ILil m2175Ll1() {
        return this.f1247IiL;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public iIlLiL m2176L11I() {
        return this.f1257il;
    }

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public boolean m2177LlLLL() {
        return this.llliI;
    }

    public ILil iIi1() {
        return new ILil(this);
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public List<lIlii> m2178iILLL1() {
        return this.f3817Ilil;
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public boolean m2179lIiI() {
        return this.I11L;
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public SocketFactory m2180lIII() {
        return this.f1252lIiI;
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public List<LL1IL> m2181lIlii() {
        return this.f1251iILLL1;
    }

    public IiL llliI() {
        return this.f1254lIlii;
    }

    @Nullable
    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public InternalCache m2182llL1ii() {
        L11I l11i = this.ILL;
        return l11i != null ? l11i.f3749ILil : this.f1248Ll1;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public llL1ii m2183lLi1LL() {
        return this.iIlLiL;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public I11li1 m2184il() {
        return this.f3816ILil;
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public List<llI> m2185lL() {
        return this.f1246IL;
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public ProxySelector m2186l() {
        return this.f1249L11I;
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public int m21871() {
        return this.f1250LlLLL;
    }

    public C0074(ILil iLil) throws NoSuchAlgorithmException, KeyStoreException {
        boolean z;
        this.f3816ILil = iLil.f3819IL1Iii;
        this.f3815I1I = iLil.f3820ILil;
        this.f1246IL = iLil.f3818I1I;
        List<lIlii> list = iLil.f1262IL;
        this.f3817Ilil = list;
        this.f1256lLi1LL = Util.immutableList(iLil.f3821Ilil);
        this.f1251iILLL1 = Util.immutableList(iLil.f1272lLi1LL);
        this.f1247IiL = iLil.f1267iILLL1;
        this.f1249L11I = iLil.f1263IiL;
        this.f1257il = iLil.f1265L11I;
        L11I l11i = iLil.f1273il;
        this.f1248Ll1 = iLil.ILL;
        this.f1252lIiI = iLil.f1264Ll1;
        Iterator<lIlii> it = list.iterator();
        loop0: while (true) {
            while (it.hasNext()) {
                z = z || it.next().m2141IL();
            }
        }
        SSLSocketFactory sSLSocketFactory = iLil.f1268lIiI;
        if (sSLSocketFactory == null && z) {
            X509TrustManager x509TrustManagerPlatformTrustManager = Util.platformTrustManager();
            this.f1245ILl = iIlLiL(x509TrustManagerPlatformTrustManager);
            this.Lil = CertificateChainCleaner.get(x509TrustManagerPlatformTrustManager);
        } else {
            this.f1245ILl = sSLSocketFactory;
            this.Lil = iLil.f1261ILl;
        }
        if (this.f1245ILl != null) {
            Platform.get().configureSslSocketFactory(this.f1245ILl);
        }
        this.LlLI1 = iLil.Lil;
        this.f1255llL1ii = iLil.LlLI1.m2110lLi1LL(this.Lil);
        this.f1254lIlii = iLil.f1271llL1ii;
        this.iIi1 = iLil.f1270lIlii;
        this.iIlLiL = iLil.iIi1;
        this.I11li1 = iLil.iIlLiL;
        this.f1258lL = iLil.I11li1;
        this.I11L = iLil.f1274lL;
        this.llliI = iLil.I11L;
        this.f1259l = iLil.llliI;
        this.f12601 = iLil.f1275l;
        this.f1250LlLLL = iLil.f12761;
        this.f1253lIII = iLil.f1266LlLLL;
        this.LL1IL = iLil.f1269lIII;
        if (this.f1256lLi1LL.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + this.f1256lLi1LL);
        }
        if (this.f1251iILLL1.contains(null)) {
            throw new IllegalStateException("Null network interceptor: " + this.f1251iILLL1);
        }
    }

    /* compiled from: OkHttpClient.java */
    /* renamed from: I丨L.丨丨$ILil */
    public static final class ILil {
        public boolean I11L;
        public boolean I11li1;

        /* renamed from: I1I, reason: collision with root package name */
        public List<llI> f3818I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public I11li1 f3819IL1Iii;

        @Nullable
        public InternalCache ILL;

        /* renamed from: ILil, reason: collision with root package name */
        @Nullable
        public Proxy f3820ILil;

        /* renamed from: IL丨丨l, reason: contains not printable characters */
        @Nullable
        public CertificateChainCleaner f1261ILl;

        /* renamed from: Ilil, reason: collision with root package name */
        public final List<LL1IL> f3821Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public List<lIlii> f1262IL;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public ProxySelector f1263IiL;
        public HostnameVerifier Lil;
        public lIiI LlLI1;

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public SocketFactory f1264Ll1;

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public iIlLiL f1265L11I;

        /* renamed from: L丨lLLL, reason: contains not printable characters */
        public int f1266LlLLL;
        public llL1ii iIi1;
        public I11L iIlLiL;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public llliI.ILil f1267iILLL1;

        /* renamed from: lIi丨I, reason: contains not printable characters */
        @Nullable
        public SSLSocketFactory f1268lIiI;

        /* renamed from: lI丨II, reason: contains not printable characters */
        public int f1269lIII;

        /* renamed from: lI丨lii, reason: contains not printable characters */
        public IiL f1270lIlii;
        public int llliI;

        /* renamed from: ll丨L1ii, reason: contains not printable characters */
        public IiL f1271llL1ii;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public final List<LL1IL> f1272lLi1LL;

        /* renamed from: 丨il, reason: contains not printable characters */
        @Nullable
        public L11I f1273il;

        /* renamed from: 丨lL, reason: contains not printable characters */
        public boolean f1274lL;

        /* renamed from: 丨l丨, reason: contains not printable characters */
        public int f1275l;

        /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
        public int f12761;

        public ILil() {
            this.f3821Ilil = new ArrayList();
            this.f1272lLi1LL = new ArrayList();
            this.f3819IL1Iii = new I11li1();
            this.f3818I1I = C0074.f1243L111;
            this.f1262IL = C0074.f1244LLlI1;
            this.f1267iILLL1 = llliI.ILL(llliI.f3788IL1Iii);
            ProxySelector proxySelector = ProxySelector.getDefault();
            this.f1263IiL = proxySelector;
            if (proxySelector == null) {
                this.f1263IiL = new NullProxySelector();
            }
            this.f1265L11I = iIlLiL.f3756IL1Iii;
            this.f1264Ll1 = SocketFactory.getDefault();
            this.Lil = OkHostnameVerifier.INSTANCE;
            this.LlLI1 = lIiI.f3765I1I;
            IiL iiL = IiL.f3727IL1Iii;
            this.f1271llL1ii = iiL;
            this.f1270lIlii = iiL;
            this.iIi1 = new llL1ii();
            this.iIlLiL = I11L.f3704IL1Iii;
            this.I11li1 = true;
            this.f1274lL = true;
            this.I11L = true;
            this.llliI = 0;
            this.f1275l = 10000;
            this.f12761 = 10000;
            this.f1266LlLLL = 10000;
            this.f1269lIII = 0;
        }

        public ILil I1I(llliI lllii) {
            Objects.requireNonNull(lllii, "eventListener == null");
            this.f1267iILLL1 = llliI.ILL(lllii);
            return this;
        }

        public C0074 IL1Iii() {
            return new C0074(this);
        }

        public ILil ILil(long j, TimeUnit timeUnit) {
            this.f1275l = Util.checkDuration("timeout", j, timeUnit);
            return this;
        }

        public ILil Ilil(long j, TimeUnit timeUnit) {
            this.f12761 = Util.checkDuration("timeout", j, timeUnit);
            return this;
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public ILil m2188IL(List<llI> list) {
            ArrayList arrayList = new ArrayList(list);
            llI lli = llI.H2_PRIOR_KNOWLEDGE;
            if (!arrayList.contains(lli) && !arrayList.contains(llI.HTTP_1_1)) {
                throw new IllegalArgumentException("protocols must contain h2_prior_knowledge or http/1.1: " + arrayList);
            }
            if (arrayList.contains(lli) && arrayList.size() > 1) {
                throw new IllegalArgumentException("protocols containing h2_prior_knowledge cannot use other protocols: " + arrayList);
            }
            if (arrayList.contains(llI.HTTP_1_0)) {
                throw new IllegalArgumentException("protocols must not contain http/1.0: " + arrayList);
            }
            if (arrayList.contains(null)) {
                throw new IllegalArgumentException("protocols must not contain null");
            }
            arrayList.remove(llI.SPDY_3);
            this.f3818I1I = Collections.unmodifiableList(arrayList);
            return this;
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public ILil m2189lLi1LL(long j, TimeUnit timeUnit) {
            this.f1266LlLLL = Util.checkDuration("timeout", j, timeUnit);
            return this;
        }

        public ILil(C0074 c0074) {
            ArrayList arrayList = new ArrayList();
            this.f3821Ilil = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f1272lLi1LL = arrayList2;
            this.f3819IL1Iii = c0074.f3816ILil;
            this.f3820ILil = c0074.f3815I1I;
            this.f3818I1I = c0074.f1246IL;
            this.f1262IL = c0074.f3817Ilil;
            arrayList.addAll(c0074.f1256lLi1LL);
            arrayList2.addAll(c0074.f1251iILLL1);
            this.f1267iILLL1 = c0074.f1247IiL;
            this.f1263IiL = c0074.f1249L11I;
            this.f1265L11I = c0074.f1257il;
            this.ILL = c0074.f1248Ll1;
            L11I l11i = c0074.ILL;
            this.f1264Ll1 = c0074.f1252lIiI;
            this.f1268lIiI = c0074.f1245ILl;
            this.f1261ILl = c0074.Lil;
            this.Lil = c0074.LlLI1;
            this.LlLI1 = c0074.f1255llL1ii;
            this.f1271llL1ii = c0074.f1254lIlii;
            this.f1270lIlii = c0074.iIi1;
            this.iIi1 = c0074.iIlLiL;
            this.iIlLiL = c0074.I11li1;
            this.I11li1 = c0074.f1258lL;
            this.f1274lL = c0074.I11L;
            this.I11L = c0074.llliI;
            this.llliI = c0074.f1259l;
            this.f1275l = c0074.f12601;
            this.f12761 = c0074.f1250LlLLL;
            this.f1266LlLLL = c0074.f1253lIII;
            this.f1269lIII = c0074.LL1IL;
        }
    }
}
