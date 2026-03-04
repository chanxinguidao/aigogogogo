package p043lLi1LL.I1I.p048iILLL1;

import com.google.android.flexbox.BuildConfig;
import com.mysql.jdbc.MysqlErrorNumbers;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.URI;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSession;
import p043lLi1LL.I1I.IL;
import p043lLi1LL.I1I.p047L11I.I1I;
import p043lLi1LL.I1I.p049lIiI.L11I;
import p043lLi1LL.I1I.p050il.iILLL1;

/* compiled from: WebSocketClient.java */
/* loaded from: classes.dex */
public abstract class ILil extends p043lLi1LL.I1I.IL1Iii implements Runnable, p043lLi1LL.I1I.ILil {
    private CountDownLatch closeLatch;
    private CountDownLatch connectLatch;
    private Thread connectReadThread;
    private int connectTimeout;
    private p043lLi1LL.I1I.p048iILLL1.IL1Iii dnsResolver;
    private p043lLi1LL.I1I.p045IiL.IL1Iii draft;
    private IL engine;
    private Map<String, String> headers;
    private OutputStream ostream;
    private Proxy proxy;
    private Socket socket;
    private SocketFactory socketFactory;
    public URI uri;
    private Thread writeThread;

    /* compiled from: WebSocketClient.java */
    public class IL1Iii implements p043lLi1LL.I1I.p048iILLL1.IL1Iii {
        public IL1Iii(ILil iLil) {
        }

        @Override // p043lLi1LL.I1I.p048iILLL1.IL1Iii
        public InetAddress IL1Iii(URI uri) throws UnknownHostException {
            return InetAddress.getByName(uri.getHost());
        }
    }

    /* compiled from: WebSocketClient.java */
    /* renamed from: l丨Li1LL.I1I.iI丨LLL1.ILil$ILil, reason: collision with other inner class name */
    public class RunnableC0083ILil implements Runnable {

        /* renamed from: ILil, reason: collision with root package name */
        public final ILil f4577ILil;

        public RunnableC0083ILil(ILil iLil) {
            this.f4577ILil = iLil;
        }

        public final void IL1Iii() throws IOException {
            try {
                if (ILil.this.socket != null) {
                    ILil.this.socket.close();
                }
            } catch (IOException e) {
                ILil.this.onWebsocketError(this.f4577ILil, e);
            }
        }

        public final void ILil() throws InterruptedException, IOException {
            while (!Thread.interrupted()) {
                try {
                    ByteBuffer byteBufferTake = ILil.this.engine.f4542I1I.take();
                    ILil.this.ostream.write(byteBufferTake.array(), 0, byteBufferTake.limit());
                    ILil.this.ostream.flush();
                } catch (InterruptedException unused) {
                    for (ByteBuffer byteBuffer : ILil.this.engine.f4542I1I) {
                        ILil.this.ostream.write(byteBuffer.array(), 0, byteBuffer.limit());
                        ILil.this.ostream.flush();
                    }
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            Thread.currentThread().setName("WebSocketWriteThread-" + Thread.currentThread().getId());
            try {
                try {
                    ILil();
                } catch (IOException e) {
                    ILil.this.handleIOException(e);
                }
            } finally {
                IL1Iii();
                ILil.this.writeThread = null;
            }
        }
    }

    public ILil(URI uri) {
        this(uri, new p043lLi1LL.I1I.p045IiL.ILil());
    }

    private int getPort() {
        int port = this.uri.getPort();
        if (port != -1) {
            return port;
        }
        String scheme = this.uri.getScheme();
        if ("wss".equals(scheme)) {
            return 443;
        }
        if ("ws".equals(scheme)) {
            return 80;
        }
        throw new IllegalArgumentException("unknown scheme: " + scheme);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleIOException(IOException iOException) {
        if (iOException instanceof SSLException) {
            onError(iOException);
        }
        this.engine.m2748lIiI();
    }

    private void reset() throws IOException {
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread == this.writeThread || threadCurrentThread == this.connectReadThread) {
            throw new IllegalStateException("You cannot initialize a reconnect out of the websocket thread. Use reconnect in another thread to insure a successful cleanup.");
        }
        try {
            closeBlocking();
            Thread thread = this.writeThread;
            if (thread != null) {
                thread.interrupt();
                this.writeThread = null;
            }
            Thread thread2 = this.connectReadThread;
            if (thread2 != null) {
                thread2.interrupt();
                this.connectReadThread = null;
            }
            this.draft.iIi1();
            Socket socket = this.socket;
            if (socket != null) {
                socket.close();
                this.socket = null;
            }
            this.connectLatch = new CountDownLatch(1);
            this.closeLatch = new CountDownLatch(1);
            this.engine = new IL(this, this.draft);
        } catch (Exception e) {
            onError(e);
            this.engine.Ilil(MysqlErrorNumbers.ER_CANT_CREATE_DB, e.getMessage());
        }
    }

    private void sendHandshake() throws iILLL1 {
        String rawPath = this.uri.getRawPath();
        String rawQuery = this.uri.getRawQuery();
        if (rawPath == null || rawPath.length() == 0) {
            rawPath = "/";
        }
        if (rawQuery != null) {
            rawPath = rawPath + '?' + rawQuery;
        }
        int port = getPort();
        StringBuilder sb = new StringBuilder();
        sb.append(this.uri.getHost());
        sb.append((port == 80 || port == 443) ? BuildConfig.FLAVOR : ":" + port);
        String string = sb.toString();
        p043lLi1LL.I1I.p049lIiI.IL il = new p043lLi1LL.I1I.p049lIiI.IL();
        il.mo2820iILLL1(rawPath);
        il.I1I("Host", string);
        Map<String, String> map = this.headers;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                il.I1I(entry.getKey(), entry.getValue());
            }
        }
        this.engine.m2740LIll(il);
    }

    public void addHeader(String str, String str2) {
        if (this.headers == null) {
            this.headers = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        }
        this.headers.put(str, str2);
    }

    public void clearHeaders() {
        this.headers = null;
    }

    public void close() {
        if (this.writeThread != null) {
            this.engine.IL1Iii(1000);
        }
    }

    public void closeBlocking() throws InterruptedException {
        close();
        this.closeLatch.await();
    }

    public void closeConnection(int i, String str) {
        this.engine.Ilil(i, str);
    }

    public void connect() {
        if (this.connectReadThread != null) {
            throw new IllegalStateException("WebSocketClient objects are not reuseable");
        }
        Thread thread = new Thread(this);
        this.connectReadThread = thread;
        thread.setName("WebSocketConnectReadThread-" + this.connectReadThread.getId());
        this.connectReadThread.start();
    }

    public boolean connectBlocking() throws InterruptedException {
        connect();
        this.connectLatch.await();
        return this.engine.m2749lIII();
    }

    public <T> T getAttachment() {
        return (T) this.engine.LlLI1();
    }

    public p043lLi1LL.I1I.ILil getConnection() {
        return this.engine;
    }

    @Override // p043lLi1LL.I1I.IL1Iii
    public Collection<p043lLi1LL.I1I.ILil> getConnections() {
        return Collections.singletonList(this.engine);
    }

    public p043lLi1LL.I1I.p045IiL.IL1Iii getDraft() {
        return this.draft;
    }

    @Override // p043lLi1LL.I1I.lLi1LL
    public InetSocketAddress getLocalSocketAddress(p043lLi1LL.I1I.ILil iLil) {
        Socket socket = this.socket;
        if (socket != null) {
            return (InetSocketAddress) socket.getLocalSocketAddress();
        }
        return null;
    }

    public p043lLi1LL.I1I.p047L11I.IL getReadyState() {
        return this.engine.iIi1();
    }

    @Override // p043lLi1LL.I1I.lLi1LL
    public InetSocketAddress getRemoteSocketAddress(p043lLi1LL.I1I.ILil iLil) {
        Socket socket = this.socket;
        if (socket != null) {
            return (InetSocketAddress) socket.getRemoteSocketAddress();
        }
        return null;
    }

    public String getResourceDescriptor() {
        return this.uri.getPath();
    }

    public SSLSession getSSLSession() {
        return this.engine.I11li1();
    }

    public Socket getSocket() {
        return this.socket;
    }

    public URI getURI() {
        return this.uri;
    }

    public boolean hasBufferedData() {
        return this.engine.I11L();
    }

    public boolean hasSSLSupport() {
        return this.engine.llliI();
    }

    public boolean isClosed() {
        return this.engine.m2756l();
    }

    public boolean isClosing() {
        return this.engine.m27591();
    }

    public boolean isFlushAndClose() {
        return this.engine.m2744LlLLL();
    }

    public boolean isOpen() {
        return this.engine.m2749lIII();
    }

    public abstract void onClose(int i, String str, boolean z);

    public void onCloseInitiated(int i, String str) {
    }

    public void onClosing(int i, String str, boolean z) {
    }

    public abstract void onError(Exception exc);

    public abstract void onMessage(String str);

    public void onMessage(ByteBuffer byteBuffer) {
    }

    public abstract void onOpen(L11I l11i);

    public void onSetSSLParameters(SSLParameters sSLParameters) {
        sSLParameters.setEndpointIdentificationAlgorithm("HTTPS");
    }

    @Override // p043lLi1LL.I1I.lLi1LL
    public final void onWebsocketClose(p043lLi1LL.I1I.ILil iLil, int i, String str, boolean z) {
        stopConnectionLostTimer();
        Thread thread = this.writeThread;
        if (thread != null) {
            thread.interrupt();
        }
        onClose(i, str, z);
        this.connectLatch.countDown();
        this.closeLatch.countDown();
    }

    @Override // p043lLi1LL.I1I.lLi1LL
    public void onWebsocketCloseInitiated(p043lLi1LL.I1I.ILil iLil, int i, String str) {
        onCloseInitiated(i, str);
    }

    @Override // p043lLi1LL.I1I.lLi1LL
    public void onWebsocketClosing(p043lLi1LL.I1I.ILil iLil, int i, String str, boolean z) {
        onClosing(i, str, z);
    }

    @Override // p043lLi1LL.I1I.lLi1LL
    public final void onWebsocketError(p043lLi1LL.I1I.ILil iLil, Exception exc) {
        onError(exc);
    }

    @Override // p043lLi1LL.I1I.lLi1LL
    public final void onWebsocketMessage(p043lLi1LL.I1I.ILil iLil, String str) {
        onMessage(str);
    }

    @Override // p043lLi1LL.I1I.lLi1LL
    public final void onWebsocketOpen(p043lLi1LL.I1I.ILil iLil, p043lLi1LL.I1I.p049lIiI.iILLL1 iilll1) {
        startConnectionLostTimer();
        onOpen((L11I) iilll1);
        this.connectLatch.countDown();
    }

    @Override // p043lLi1LL.I1I.lLi1LL
    public final void onWriteDemand(p043lLi1LL.I1I.ILil iLil) {
    }

    public void reconnect() throws IOException {
        reset();
        connect();
    }

    public boolean reconnectBlocking() throws InterruptedException, IOException {
        reset();
        return connectBlocking();
    }

    public String removeHeader(String str) {
        Map<String, String> map = this.headers;
        if (map == null) {
            return null;
        }
        return map.remove(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003e A[Catch: InternalError -> 0x00fb, Exception -> 0x012a, TryCatch #4 {Exception -> 0x012a, InternalError -> 0x00fb, blocks: (B:3:0x0001, B:5:0x0007, B:12:0x0024, B:14:0x003e, B:17:0x0059, B:19:0x0067, B:20:0x0086, B:22:0x008c, B:23:0x0098, B:6:0x000e, B:8:0x0012, B:9:0x001d, B:40:0x00f5, B:41:0x00fa), top: B:53:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008c A[Catch: InternalError -> 0x00fb, Exception -> 0x012a, TryCatch #4 {Exception -> 0x012a, InternalError -> 0x00fb, blocks: (B:3:0x0001, B:5:0x0007, B:12:0x0024, B:14:0x003e, B:17:0x0059, B:19:0x0067, B:20:0x0086, B:22:0x008c, B:23:0x0098, B:6:0x000e, B:8:0x0012, B:9:0x001d, B:40:0x00f5, B:41:0x00fa), top: B:53:0x0001 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.security.NoSuchAlgorithmException, java.io.IOException, java.security.KeyManagementException {
        /*
            Method dump skipped, instructions count: 314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p043lLi1LL.I1I.p048iILLL1.ILil.run():void");
    }

    public void send(String str) {
        this.engine.m2739L111(str);
    }

    public void sendFragmentedFrame(I1I i1i, ByteBuffer byteBuffer, boolean z) {
        this.engine.m2747l1IIi1(i1i, byteBuffer, z);
    }

    @Override // p043lLi1LL.I1I.ILil
    public void sendFrame(p043lLi1LL.I1I.p046Ll1.iILLL1 iilll1) {
        this.engine.sendFrame(iilll1);
    }

    public void sendPing() throws NullPointerException {
        this.engine.m2753iILLl();
    }

    public <T> void setAttachment(T t) {
        this.engine.m2735IIi(t);
    }

    public void setDnsResolver(p043lLi1LL.I1I.p048iILLL1.IL1Iii iL1Iii) {
        this.dnsResolver = iL1Iii;
    }

    public void setProxy(Proxy proxy) {
        if (proxy == null) {
            throw new IllegalArgumentException();
        }
        this.proxy = proxy;
    }

    @Deprecated
    public void setSocket(Socket socket) {
        if (this.socket != null) {
            throw new IllegalStateException("socket has already been set");
        }
        this.socket = socket;
    }

    public void setSocketFactory(SocketFactory socketFactory) {
        this.socketFactory = socketFactory;
    }

    public ILil(URI uri, p043lLi1LL.I1I.p045IiL.IL1Iii iL1Iii) {
        this(uri, iL1Iii, null, 0);
    }

    @Override // p043lLi1LL.I1I.lLi1LL
    public final void onWebsocketMessage(p043lLi1LL.I1I.ILil iLil, ByteBuffer byteBuffer) {
        onMessage(byteBuffer);
    }

    public void send(byte[] bArr) {
        this.engine.llI(bArr);
    }

    public void sendFrame(Collection<p043lLi1LL.I1I.p046Ll1.iILLL1> collection) {
        this.engine.m2742L1l(collection);
    }

    public ILil(URI uri, Map<String, String> map) {
        this(uri, new p043lLi1LL.I1I.p045IiL.ILil(), map);
    }

    public void close(int i) {
        this.engine.IL1Iii(i);
    }

    public InetSocketAddress getLocalSocketAddress() {
        return this.engine.m2750lIlii();
    }

    public InetSocketAddress getRemoteSocketAddress() {
        return this.engine.iIlLiL();
    }

    public void send(ByteBuffer byteBuffer) {
        this.engine.m2758LLlI1(byteBuffer);
    }

    public ILil(URI uri, p043lLi1LL.I1I.p045IiL.IL1Iii iL1Iii, Map<String, String> map) {
        this(uri, iL1Iii, map, 0);
    }

    public void close(int i, String str) {
        this.engine.ILil(i, str);
    }

    public boolean connectBlocking(long j, TimeUnit timeUnit) throws InterruptedException {
        connect();
        return this.connectLatch.await(j, timeUnit) && this.engine.m2749lIII();
    }

    public ILil(URI uri, p043lLi1LL.I1I.p045IiL.IL1Iii iL1Iii, Map<String, String> map, int i) {
        this.uri = null;
        this.engine = null;
        this.socket = null;
        this.socketFactory = null;
        this.proxy = Proxy.NO_PROXY;
        this.connectLatch = new CountDownLatch(1);
        this.closeLatch = new CountDownLatch(1);
        this.connectTimeout = 0;
        this.dnsResolver = null;
        if (uri == null) {
            throw new IllegalArgumentException();
        }
        if (iL1Iii != null) {
            this.uri = uri;
            this.draft = iL1Iii;
            this.dnsResolver = new IL1Iii(this);
            if (map != null) {
                TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                this.headers = treeMap;
                treeMap.putAll(map);
            }
            this.connectTimeout = i;
            setTcpNoDelay(false);
            setReuseAddr(false);
            this.engine = new IL(this, iL1Iii);
            return;
        }
        throw new IllegalArgumentException("null as draft is permitted for `WebSocketServer` only!");
    }
}
