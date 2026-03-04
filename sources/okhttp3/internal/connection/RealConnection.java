package okhttp3.internal.connection;

import Ilil.IL;
import Ilil.lIiI;
import Ilil.lL;
import Ilil.lLi1LL;
import androidx.recyclerview.widget.RecyclerView;
import com.mysql.jdbc.CharsetMapping;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import okhttp3.internal.Internal;
import okhttp3.internal.Util;
import okhttp3.internal.Version;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http1.Http1ExchangeCodec;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2ExchangeCodec;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.tls.OkHostnameVerifier;
import okhttp3.internal.ws.RealWebSocket;
import p039IL.C0074;
import p039IL.C0143ill;
import p039IL.C0144lIII;
import p039IL.C1;
import p039IL.IIi;
import p039IL.ILL;
import p039IL.L1l;
import p039IL.LL1IL;
import p039IL.LlLI1;
import p039IL.lIlii;
import p039IL.llI;
import p039IL.llliI;

/* loaded from: classes.dex */
public final class RealConnection extends Http2Connection.Listener implements LlLI1 {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int MAX_TUNNEL_ATTEMPTS = 21;
    private static final String NPE_THROW_WITH_NULL = "throw with null exception";
    public final RealConnectionPool connectionPool;
    private C1 handshake;
    private Http2Connection http2Connection;
    public boolean noNewExchanges;
    private llI protocol;
    private Socket rawSocket;
    private int refusedStreamCount;
    private final C0143ill route;
    public int routeFailureCount;
    private IL sink;
    private Socket socket;
    private lLi1LL source;
    public int successCount;
    private int allocationLimit = 1;
    public final List<Reference<Transmitter>> transmitters = new ArrayList();
    public long idleAtNanos = RecyclerView.FOREVER_NS;

    public RealConnection(RealConnectionPool realConnectionPool, C0143ill c0143ill) {
        this.connectionPool = realConnectionPool;
        this.route = c0143ill;
    }

    private void connectSocket(int i, int i2, ILL ill, llliI lllii) throws IOException {
        Proxy proxyILil = this.route.ILil();
        this.rawSocket = (proxyILil.type() == Proxy.Type.DIRECT || proxyILil.type() == Proxy.Type.HTTP) ? this.route.IL1Iii().m2164il().createSocket() : new Socket(proxyILil);
        lllii.m2155lLi1LL(ill, this.route.m2105IL(), proxyILil);
        this.rawSocket.setSoTimeout(i2);
        try {
            Platform.get().connectSocket(this.rawSocket, this.route.m2105IL(), i);
            try {
                this.source = lIiI.m2034IL(lIiI.m2039lIiI(this.rawSocket));
                this.sink = lIiI.I1I(lIiI.m2037L11I(this.rawSocket));
            } catch (NullPointerException e) {
                if (NPE_THROW_WITH_NULL.equals(e.getMessage())) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.route.m2105IL());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    private void connectTls(ConnectionSpecSelector connectionSpecSelector) throws Throwable {
        p039IL.lLi1LL lli1llIL1Iii = this.route.IL1Iii();
        SSLSocket sSLSocket = null;
        try {
            try {
                SSLSocket sSLSocket2 = (SSLSocket) lli1llIL1Iii.ILL().createSocket(this.rawSocket, lli1llIL1Iii.m2160Ll1().m2119lIiI(), lli1llIL1Iii.m2160Ll1().m2126l(), true);
                try {
                    lIlii liliiConfigureSecureSocket = connectionSpecSelector.configureSecureSocket(sSLSocket2);
                    if (liliiConfigureSecureSocket.m2143lLi1LL()) {
                        Platform.get().configureTlsExtensions(sSLSocket2, lli1llIL1Iii.m2160Ll1().m2119lIiI(), lli1llIL1Iii.m2163lLi1LL());
                    }
                    sSLSocket2.startHandshake();
                    SSLSession session = sSLSocket2.getSession();
                    C1 c1ILil = C1.ILil(session);
                    if (lli1llIL1Iii.Ilil().verify(lli1llIL1Iii.m2160Ll1().m2119lIiI(), session)) {
                        lli1llIL1Iii.IL1Iii().IL1Iii(lli1llIL1Iii.m2160Ll1().m2119lIiI(), c1ILil.m2191IL());
                        String selectedProtocol = liliiConfigureSecureSocket.m2143lLi1LL() ? Platform.get().getSelectedProtocol(sSLSocket2) : null;
                        this.socket = sSLSocket2;
                        this.source = lIiI.m2034IL(lIiI.m2039lIiI(sSLSocket2));
                        this.sink = lIiI.I1I(lIiI.m2037L11I(this.socket));
                        this.handshake = c1ILil;
                        this.protocol = selectedProtocol != null ? llI.get(selectedProtocol) : llI.HTTP_1_1;
                        if (sSLSocket2 != null) {
                            Platform.get().afterHandshake(sSLSocket2);
                            return;
                        }
                        return;
                    }
                    List<Certificate> listM2191IL = c1ILil.m2191IL();
                    if (listM2191IL.isEmpty()) {
                        throw new SSLPeerUnverifiedException("Hostname " + lli1llIL1Iii.m2160Ll1().m2119lIiI() + " not verified (no certificates)");
                    }
                    X509Certificate x509Certificate = (X509Certificate) listM2191IL.get(0);
                    throw new SSLPeerUnverifiedException("Hostname " + lli1llIL1Iii.m2160Ll1().m2119lIiI() + " not verified:\n    certificate: " + p039IL.lIiI.I1I(x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + OkHostnameVerifier.allSubjectAltNames(x509Certificate));
                } catch (AssertionError e) {
                    e = e;
                    if (!Util.isAndroidGetsocknameError(e)) {
                        throw e;
                    }
                    throw new IOException(e);
                } catch (Throwable th) {
                    th = th;
                    sSLSocket = sSLSocket2;
                    if (sSLSocket != null) {
                        Platform.get().afterHandshake(sSLSocket);
                    }
                    Util.closeQuietly((Socket) sSLSocket);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (AssertionError e2) {
            e = e2;
        }
    }

    private void connectTunnel(int i, int i2, int i3, ILL ill, llliI lllii) throws IOException {
        L1l l1lCreateTunnelRequest = createTunnelRequest();
        C0144lIII c0144lIIIM2083il = l1lCreateTunnelRequest.m2083il();
        for (int i4 = 0; i4 < 21; i4++) {
            connectSocket(i, i2, ill, lllii);
            l1lCreateTunnelRequest = createTunnel(i2, i3, l1lCreateTunnelRequest, c0144lIIIM2083il);
            if (l1lCreateTunnelRequest == null) {
                return;
            }
            Util.closeQuietly(this.rawSocket);
            this.rawSocket = null;
            this.sink = null;
            this.source = null;
            lllii.m2148IL(ill, this.route.m2105IL(), this.route.ILil(), null);
        }
    }

    private L1l createTunnel(int i, int i2, L1l l1l, C0144lIII c0144lIII) throws IOException {
        String str = "CONNECT " + Util.hostHeader(c0144lIII, true) + " HTTP/1.1";
        while (true) {
            Http1ExchangeCodec http1ExchangeCodec = new Http1ExchangeCodec(null, null, this.source, this.sink);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.source.timeout().timeout(i, timeUnit);
            this.sink.timeout().timeout(i2, timeUnit);
            http1ExchangeCodec.writeRequest(l1l.Ilil(), str);
            http1ExchangeCodec.finishRequest();
            IIi.IL1Iii responseHeaders = http1ExchangeCodec.readResponseHeaders(false);
            responseHeaders.m2071llL1ii(l1l);
            IIi iIiI1I = responseHeaders.I1I();
            http1ExchangeCodec.skipConnectBody(iIiI1I);
            int iM2055L11 = iIiI1I.m2055L11();
            if (iM2055L11 == 200) {
                if (this.source.mo2013il().ILL() && this.sink.IL1Iii().ILL()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (iM2055L11 != 407) {
                throw new IOException("Unexpected response code for CONNECT: " + iIiI1I.m2055L11());
            }
            L1l l1lIL1Iii = this.route.IL1Iii().m2159IiL().IL1Iii(this.route, iIiI1I);
            if (l1lIL1Iii == null) {
                throw new IOException("Failed to authenticate with proxy");
            }
            if ("close".equalsIgnoreCase(iIiI1I.m2052IIiI("Connection"))) {
                return l1lIL1Iii;
            }
            l1l = l1lIL1Iii;
        }
    }

    private L1l createTunnelRequest() throws IOException {
        L1l.IL1Iii iL1Iii = new L1l.IL1Iii();
        iL1Iii.m2089il(this.route.IL1Iii().m2160Ll1());
        iL1Iii.Ilil("CONNECT", null);
        iL1Iii.I1I("Host", Util.hostHeader(this.route.IL1Iii().m2160Ll1(), true));
        iL1Iii.I1I("Proxy-Connection", "Keep-Alive");
        iL1Iii.I1I("User-Agent", Version.userAgent());
        L1l l1lILil = iL1Iii.ILil();
        IIi.IL1Iii iL1Iii2 = new IIi.IL1Iii();
        iL1Iii2.m2071llL1ii(l1lILil);
        iL1Iii2.Lil(llI.HTTP_1_1);
        iL1Iii2.m2068iILLL1(407);
        iL1Iii2.m2066Ll1("Preemptive Authenticate");
        iL1Iii2.ILil(Util.EMPTY_RESPONSE);
        iL1Iii2.m2070lIlii(-1L);
        iL1Iii2.LlLI1(-1L);
        iL1Iii2.m2067L11I("Proxy-Authenticate", "OkHttp-Preemptive");
        L1l l1lIL1Iii = this.route.IL1Iii().m2159IiL().IL1Iii(this.route, iL1Iii2.I1I());
        return l1lIL1Iii != null ? l1lIL1Iii : l1lILil;
    }

    private void establishProtocol(ConnectionSpecSelector connectionSpecSelector, int i, ILL ill, llliI lllii) throws Throwable {
        if (this.route.IL1Iii().ILL() != null) {
            lllii.llliI(ill);
            connectTls(connectionSpecSelector);
            lllii.I11L(ill, this.handshake);
            if (this.protocol == llI.HTTP_2) {
                startHttp2(i);
                return;
            }
            return;
        }
        List<llI> listM2163lLi1LL = this.route.IL1Iii().m2163lLi1LL();
        llI lli = llI.H2_PRIOR_KNOWLEDGE;
        if (!listM2163lLi1LL.contains(lli)) {
            this.socket = this.rawSocket;
            this.protocol = llI.HTTP_1_1;
        } else {
            this.socket = this.rawSocket;
            this.protocol = lli;
            startHttp2(i);
        }
    }

    private boolean routeMatchesAny(List<C0143ill> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C0143ill c0143ill = list.get(i);
            if (c0143ill.ILil().type() == Proxy.Type.DIRECT && this.route.ILil().type() == Proxy.Type.DIRECT && this.route.m2105IL().equals(c0143ill.m2105IL())) {
                return true;
            }
        }
        return false;
    }

    private void startHttp2(int i) throws IOException {
        this.socket.setSoTimeout(0);
        Http2Connection http2ConnectionBuild = new Http2Connection.Builder(true).socket(this.socket, this.route.IL1Iii().m2160Ll1().m2119lIiI(), this.source, this.sink).listener(this).pingIntervalMillis(i).build();
        this.http2Connection = http2ConnectionBuild;
        http2ConnectionBuild.start();
    }

    public static RealConnection testConnection(RealConnectionPool realConnectionPool, C0143ill c0143ill, Socket socket, long j) {
        RealConnection realConnection = new RealConnection(realConnectionPool, c0143ill);
        realConnection.socket = socket;
        realConnection.idleAtNanos = j;
        return realConnection;
    }

    public void cancel() throws IOException {
        Util.closeQuietly(this.rawSocket);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f4 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0142 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void connect(int r17, int r18, int r19, int r20, boolean r21, p039IL.ILL r22, p039IL.llliI r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RealConnection.connect(int, int, int, int, boolean, I丨L.ILL, I丨L.llliI):void");
    }

    public C1 handshake() {
        return this.handshake;
    }

    public boolean isEligible(p039IL.lLi1LL lli1ll, @Nullable List<C0143ill> list) {
        if (this.transmitters.size() >= this.allocationLimit || this.noNewExchanges || !Internal.instance.equalsNonHost(this.route.IL1Iii(), lli1ll)) {
            return false;
        }
        if (lli1ll.m2160Ll1().m2119lIiI().equals(route().IL1Iii().m2160Ll1().m2119lIiI())) {
            return true;
        }
        if (this.http2Connection == null || list == null || !routeMatchesAny(list) || lli1ll.Ilil() != OkHostnameVerifier.INSTANCE || !supportsUrl(lli1ll.m2160Ll1())) {
            return false;
        }
        try {
            lli1ll.IL1Iii().IL1Iii(lli1ll.m2160Ll1().m2119lIiI(), handshake().m2191IL());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public boolean isHealthy(boolean z) throws SocketException {
        if (this.socket.isClosed() || this.socket.isInputShutdown() || this.socket.isOutputShutdown()) {
            return false;
        }
        Http2Connection http2Connection = this.http2Connection;
        if (http2Connection != null) {
            return http2Connection.isHealthy(System.nanoTime());
        }
        if (z) {
            try {
                int soTimeout = this.socket.getSoTimeout();
                try {
                    this.socket.setSoTimeout(1);
                    return !this.source.ILL();
                } finally {
                    this.socket.setSoTimeout(soTimeout);
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    public boolean isMultiplexed() {
        return this.http2Connection != null;
    }

    public ExchangeCodec newCodec(C0074 c0074, LL1IL.IL1Iii iL1Iii) throws SocketException {
        if (this.http2Connection != null) {
            return new Http2ExchangeCodec(c0074, this, iL1Iii, this.http2Connection);
        }
        this.socket.setSoTimeout(iL1Iii.readTimeoutMillis());
        lL lLVarTimeout = this.source.timeout();
        long timeoutMillis = iL1Iii.readTimeoutMillis();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        lLVarTimeout.timeout(timeoutMillis, timeUnit);
        this.sink.timeout().timeout(iL1Iii.writeTimeoutMillis(), timeUnit);
        return new Http1ExchangeCodec(c0074, this, this.source, this.sink);
    }

    public RealWebSocket.Streams newWebSocketStreams(final Exchange exchange) throws SocketException {
        this.socket.setSoTimeout(0);
        noNewExchanges();
        return new RealWebSocket.Streams(true, this.source, this.sink) { // from class: okhttp3.internal.connection.RealConnection.1
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                exchange.bodyComplete(-1L, true, true, null);
            }
        };
    }

    public void noNewExchanges() {
        synchronized (this.connectionPool) {
            this.noNewExchanges = true;
        }
    }

    @Override // okhttp3.internal.http2.Http2Connection.Listener
    public void onSettings(Http2Connection http2Connection) {
        synchronized (this.connectionPool) {
            this.allocationLimit = http2Connection.maxConcurrentStreams();
        }
    }

    @Override // okhttp3.internal.http2.Http2Connection.Listener
    public void onStream(Http2Stream http2Stream) throws IOException {
        http2Stream.close(ErrorCode.REFUSED_STREAM, null);
    }

    public llI protocol() {
        return this.protocol;
    }

    public C0143ill route() {
        return this.route;
    }

    public Socket socket() {
        return this.socket;
    }

    public boolean supportsUrl(C0144lIII c0144lIII) {
        if (c0144lIII.m2126l() != this.route.IL1Iii().m2160Ll1().m2126l()) {
            return false;
        }
        if (c0144lIII.m2119lIiI().equals(this.route.IL1Iii().m2160Ll1().m2119lIiI())) {
            return true;
        }
        return this.handshake != null && OkHostnameVerifier.INSTANCE.verify(c0144lIII.m2119lIiI(), (X509Certificate) this.handshake.m2191IL().get(0));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(this.route.IL1Iii().m2160Ll1().m2119lIiI());
        sb.append(":");
        sb.append(this.route.IL1Iii().m2160Ll1().m2126l());
        sb.append(", proxy=");
        sb.append(this.route.ILil());
        sb.append(" hostAddress=");
        sb.append(this.route.m2105IL());
        sb.append(" cipherSuite=");
        C1 c1 = this.handshake;
        sb.append(c1 != null ? c1.IL1Iii() : CharsetMapping.COLLATION_NOT_DEFINED);
        sb.append(" protocol=");
        sb.append(this.protocol);
        sb.append('}');
        return sb.toString();
    }

    public void trackFailure(@Nullable IOException iOException) {
        synchronized (this.connectionPool) {
            if (iOException instanceof StreamResetException) {
                ErrorCode errorCode = ((StreamResetException) iOException).errorCode;
                if (errorCode == ErrorCode.REFUSED_STREAM) {
                    int i = this.refusedStreamCount + 1;
                    this.refusedStreamCount = i;
                    if (i > 1) {
                        this.noNewExchanges = true;
                        this.routeFailureCount++;
                    }
                } else if (errorCode != ErrorCode.CANCEL) {
                    this.noNewExchanges = true;
                    this.routeFailureCount++;
                }
            } else if (!isMultiplexed() || (iOException instanceof ConnectionShutdownException)) {
                this.noNewExchanges = true;
                if (this.successCount == 0) {
                    if (iOException != null) {
                        this.connectionPool.connectFailed(this.route, iOException);
                    }
                    this.routeFailureCount++;
                }
            }
        }
    }
}
