package p043lLi1LL.I1I;

import com.google.android.flexbox.BuildConfig;
import com.mysql.jdbc.MysqlErrorNumbers;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectionKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import javax.net.ssl.SSLSession;
import p043lLi1LL.I1I.p045IiL.IL1Iii;
import p043lLi1LL.I1I.p046Ll1.iILLL1;
import p043lLi1LL.I1I.p047L11I.lLi1LL;
import p043lLi1LL.I1I.p049lIiI.L11I;
import p043lLi1LL.I1I.p050il.C0163il;
import p043lLi1LL.I1I.p050il.IiL;
import p043lLi1LL.p052IL.I1I;
import p043lLi1LL.p052IL.ILil;

/* compiled from: WebSocketImpl.java */
/* renamed from: l丨Li1LL.I1I.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public class IL implements ILil {

    /* renamed from: I1I, reason: collision with root package name */
    public final BlockingQueue<ByteBuffer> f4542I1I;
    public lLi1LL ILL;

    /* renamed from: Ilil, reason: collision with root package name */
    public SelectionKey f4544Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final lLi1LL f2077IL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public List<IL1Iii> f2080L11I;
    public Object iIlLiL;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public ByteChannel f2085lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public IL1Iii f2086il;

    /* renamed from: ILil, reason: collision with root package name */
    public final ILil f4543ILil = I1I.m2907L11I(IL.class);

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f2081iILLL1 = false;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public volatile p043lLi1LL.I1I.p047L11I.IL f2078IiL = p043lLi1LL.I1I.p047L11I.IL.NOT_YET_CONNECTED;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public ByteBuffer f2079Ll1 = ByteBuffer.allocate(0);

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public p043lLi1LL.I1I.p049lIiI.IL1Iii f2082lIiI = null;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public String f2076ILl = null;
    public Integer Lil = null;
    public Boolean LlLI1 = null;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public String f2084llL1ii = null;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public long f2083lIlii = System.nanoTime();
    public final Object iIi1 = new Object();

    public IL(lLi1LL lli1ll, IL1Iii iL1Iii) {
        this.f2086il = null;
        if (lli1ll == null || (iL1Iii == null && this.ILL == lLi1LL.SERVER)) {
            throw new IllegalArgumentException("parameters must not be null");
        }
        this.f4542I1I = new LinkedBlockingQueue();
        new LinkedBlockingQueue();
        this.f2077IL = lli1ll;
        this.ILL = lLi1LL.CLIENT;
        if (iL1Iii != null) {
            this.f2086il = iL1Iii.mo2771lLi1LL();
        }
    }

    public boolean I11L() {
        return !this.f4542I1I.isEmpty();
    }

    public SSLSession I11li1() {
        if (llliI()) {
            return ((p043lLi1LL.I1I.p044ILl.IL1Iii) this.f2085lLi1LL).IL1Iii().getSession();
        }
        throw new IllegalArgumentException("This websocket uses ws instead of wss. No SSLSession available.");
    }

    public synchronized void I1I(int i, String str, boolean z) {
        p043lLi1LL.I1I.p047L11I.IL il = this.f2078IiL;
        p043lLi1LL.I1I.p047L11I.IL il2 = p043lLi1LL.I1I.p047L11I.IL.CLOSING;
        if (il == il2 || this.f2078IiL == p043lLi1LL.I1I.p047L11I.IL.CLOSED) {
            return;
        }
        if (this.f2078IiL == p043lLi1LL.I1I.p047L11I.IL.OPEN) {
            if (i == 1006) {
                this.f2078IiL = il2;
                m2734ILl(i, str, false);
                return;
            }
            if (this.f2086il.mo2766Ll1() != p043lLi1LL.I1I.p047L11I.IL1Iii.NONE) {
                try {
                    if (!z) {
                        try {
                            this.f2077IL.onWebsocketCloseInitiated(this, i, str);
                        } catch (RuntimeException e) {
                            this.f2077IL.onWebsocketError(this, e);
                        }
                    }
                    if (m2749lIII()) {
                        p043lLi1LL.I1I.p046Ll1.ILil iLil = new p043lLi1LL.I1I.p046Ll1.ILil();
                        iLil.m2810lIlii(str);
                        iLil.m2811llL1ii(i);
                        iLil.mo2809IiL();
                        sendFrame(iLil);
                    }
                } catch (p043lLi1LL.I1I.p050il.I1I e2) {
                    this.f4543ILil.error("generated frame is invalid", e2);
                    this.f2077IL.onWebsocketError(this, e2);
                    m2734ILl(MysqlErrorNumbers.ER_CANT_CREATE_DB, "generated frame is invalid", false);
                }
            }
            m2734ILl(i, str, z);
        } else if (i == -3) {
            m2734ILl(-3, str, true);
        } else if (i == 1002) {
            m2734ILl(i, str, z);
        } else {
            m2734ILl(-1, str, false);
        }
        this.f2078IiL = p043lLi1LL.I1I.p047L11I.IL.CLOSING;
        this.f2079Ll1 = null;
    }

    public void IL1Iii(int i) {
        I1I(i, BuildConfig.FLAVOR, false);
    }

    public final void ILL(ByteBuffer byteBuffer) {
        try {
            for (iILLL1 iilll1 : this.f2086il.I11li1(byteBuffer)) {
                this.f4543ILil.trace("matched frame: {}", iilll1);
                this.f2086il.Lil(this, iilll1);
            }
        } catch (IiL e) {
            if (e.getLimit() == Integer.MAX_VALUE) {
                this.f4543ILil.error("Closing due to invalid size of frame", e);
                this.f2077IL.onWebsocketError(this, e);
            }
            m2736IL(e);
        } catch (p043lLi1LL.I1I.p050il.I1I e2) {
            this.f4543ILil.error("Closing due to invalid data in frame", e2);
            this.f2077IL.onWebsocketError(this, e2);
            m2736IL(e2);
        }
    }

    public void ILil(int i, String str) {
        I1I(i, str, false);
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public synchronized void m2734ILl(int i, String str, boolean z) {
        if (this.f2081iILLL1) {
            return;
        }
        this.Lil = Integer.valueOf(i);
        this.f2076ILl = str;
        this.LlLI1 = Boolean.valueOf(z);
        this.f2081iILLL1 = true;
        this.f2077IL.onWriteDemand(this);
        try {
            this.f2077IL.onWebsocketClosing(this, i, str, z);
        } catch (RuntimeException e) {
            this.f4543ILil.error("Exception in onWebsocketClosing", e);
            this.f2077IL.onWebsocketError(this, e);
        }
        IL1Iii iL1Iii = this.f2086il;
        if (iL1Iii != null) {
            iL1Iii.iIi1();
        }
        this.f2082lIiI = null;
    }

    public void Ilil(int i, String str) {
        m2752lLi1LL(i, str, false);
    }

    /* renamed from: I丨Ii, reason: contains not printable characters */
    public <T> void m2735IIi(T t) {
        this.iIlLiL = t;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m2736IL(p043lLi1LL.I1I.p050il.I1I i1i) {
        I1I(i1i.getCloseCode(), i1i.getMessage(), false);
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final void m2737IiL(RuntimeException runtimeException) {
        m2760(Lil(500));
        m2734ILl(-1, runtimeException.getMessage(), false);
    }

    /* renamed from: L11丨, reason: contains not printable characters */
    public final void m2738L11(List<ByteBuffer> list) {
        synchronized (this.iIi1) {
            Iterator<ByteBuffer> it = list.iterator();
            while (it.hasNext()) {
                m2760(it.next());
            }
        }
    }

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public void m2739L111(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Cannot send 'null' data to a WebSocketImpl.");
        }
        m2757(this.f2086il.mo2765IiL(str, this.ILL == lLi1LL.CLIENT));
    }

    /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public void m2740LIll(p043lLi1LL.I1I.p049lIiI.ILil iLil) throws p043lLi1LL.I1I.p050il.iILLL1 {
        this.f2082lIiI = this.f2086il.mo2769lIiI(iLil);
        this.f2084llL1ii = iLil.IL1Iii();
        try {
            this.f2077IL.onWebsocketHandshakeSentAsClient(this, this.f2082lIiI);
            m2738L11(this.f2086il.m2772il(this.f2082lIiI));
        } catch (RuntimeException e) {
            this.f4543ILil.error("Exception in startHandshake", e);
            this.f2077IL.onWebsocketError(this, e);
            throw new p043lLi1LL.I1I.p050il.iILLL1("rejected because of " + e);
        } catch (p043lLi1LL.I1I.p050il.I1I unused) {
            throw new p043lLi1LL.I1I.p050il.iILLL1("Handshake data rejected by client.");
        }
    }

    public final void LL1IL(p043lLi1LL.I1I.p049lIiI.iILLL1 iilll1) {
        this.f4543ILil.trace("open using draft: {}", this.f2086il);
        this.f2078IiL = p043lLi1LL.I1I.p047L11I.IL.OPEN;
        try {
            this.f2077IL.onWebsocketOpen(this, iilll1);
        } catch (RuntimeException e) {
            this.f2077IL.onWebsocketError(this, e);
        }
    }

    public final ByteBuffer Lil(int i) {
        String str = i != 404 ? "500 Internal Server Error" : "404 WebSocket Upgrade Failure";
        return ByteBuffer.wrap(p043lLi1LL.I1I.LlLI1.I1I.IL1Iii("HTTP/1.1 " + str + "\r\nContent-Type: text/html\nServer: TooTallNate Java-WebSocket\r\nContent-Length: " + (str.length() + 48) + "\r\n\r\n<html><head></head><body><h1>" + str + "</h1></body></html>"));
    }

    public <T> T LlLI1() {
        return (T) this.iIlLiL;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final boolean m2741Ll1(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        lLi1LL lli1ll;
        p043lLi1LL.I1I.p049lIiI.iILLL1 iilll1M2773lL;
        if (this.f2079Ll1.capacity() == 0) {
            byteBuffer2 = byteBuffer;
        } else {
            if (this.f2079Ll1.remaining() < byteBuffer.remaining()) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.f2079Ll1.capacity() + byteBuffer.remaining());
                this.f2079Ll1.flip();
                byteBufferAllocate.put(this.f2079Ll1);
                this.f2079Ll1 = byteBufferAllocate;
            }
            this.f2079Ll1.put(byteBuffer);
            this.f2079Ll1.flip();
            byteBuffer2 = this.f2079Ll1;
        }
        byteBuffer2.mark();
        try {
            try {
                lli1ll = this.ILL;
            } catch (p043lLi1LL.I1I.p050il.iILLL1 e) {
                this.f4543ILil.trace("Closing due to invalid handshake", (Throwable) e);
                m2736IL(e);
            }
        } catch (p043lLi1LL.I1I.p050il.ILil e2) {
            if (this.f2079Ll1.capacity() == 0) {
                byteBuffer2.reset();
                int preferredSize = e2.getPreferredSize();
                if (preferredSize == 0) {
                    preferredSize = byteBuffer2.capacity() + 16;
                }
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(preferredSize);
                this.f2079Ll1 = byteBufferAllocate2;
                byteBufferAllocate2.put(byteBuffer);
            } else {
                ByteBuffer byteBuffer3 = this.f2079Ll1;
                byteBuffer3.position(byteBuffer3.limit());
                ByteBuffer byteBuffer4 = this.f2079Ll1;
                byteBuffer4.limit(byteBuffer4.capacity());
            }
        }
        if (lli1ll != lLi1LL.SERVER) {
            if (lli1ll == lLi1LL.CLIENT) {
                this.f2086il.iIlLiL(lli1ll);
                p043lLi1LL.I1I.p049lIiI.iILLL1 iilll1M2773lL2 = this.f2086il.m2773lL(byteBuffer2);
                if (!(iilll1M2773lL2 instanceof L11I)) {
                    this.f4543ILil.trace("Closing due to protocol error: wrong http function");
                    m2734ILl(MysqlErrorNumbers.ER_NO, "wrong http function", false);
                    return false;
                }
                L11I l11i = (L11I) iilll1M2773lL2;
                if (this.f2086il.IL1Iii(this.f2082lIiI, l11i) == p043lLi1LL.I1I.p047L11I.ILil.MATCHED) {
                    try {
                        this.f2077IL.onWebsocketHandshakeReceivedAsClient(this, this.f2082lIiI, l11i);
                        LL1IL(l11i);
                        return true;
                    } catch (RuntimeException e3) {
                        this.f4543ILil.error("Closing since client was never connected", e3);
                        this.f2077IL.onWebsocketError(this, e3);
                        m2734ILl(-1, e3.getMessage(), false);
                        return false;
                    } catch (p043lLi1LL.I1I.p050il.I1I e4) {
                        this.f4543ILil.trace("Closing due to invalid data exception. Possible handshake rejection", (Throwable) e4);
                        m2734ILl(e4.getCloseCode(), e4.getMessage(), false);
                        return false;
                    }
                }
                this.f4543ILil.trace("Closing due to protocol error: draft {} refuses handshake", this.f2086il);
                ILil(MysqlErrorNumbers.ER_NO, "draft " + this.f2086il + " refuses handshake");
            }
            return false;
        }
        IL1Iii iL1Iii = this.f2086il;
        if (iL1Iii != null) {
            p043lLi1LL.I1I.p049lIiI.iILLL1 iilll1M2773lL3 = iL1Iii.m2773lL(byteBuffer2);
            if (!(iilll1M2773lL3 instanceof p043lLi1LL.I1I.p049lIiI.IL1Iii)) {
                this.f4543ILil.trace("Closing due to protocol error: wrong http function");
                m2734ILl(MysqlErrorNumbers.ER_NO, "wrong http function", false);
                return false;
            }
            p043lLi1LL.I1I.p049lIiI.IL1Iii iL1Iii2 = (p043lLi1LL.I1I.p049lIiI.IL1Iii) iilll1M2773lL3;
            if (this.f2086il.ILil(iL1Iii2) == p043lLi1LL.I1I.p047L11I.ILil.MATCHED) {
                LL1IL(iL1Iii2);
                return true;
            }
            this.f4543ILil.trace("Closing due to protocol error: the handshake did finally not match");
            ILil(MysqlErrorNumbers.ER_NO, "the handshake did finally not match");
            return false;
        }
        Iterator<IL1Iii> it = this.f2080L11I.iterator();
        while (it.hasNext()) {
            IL1Iii iL1IiiMo2771lLi1LL = it.next().mo2771lLi1LL();
            try {
                iL1IiiMo2771lLi1LL.iIlLiL(this.ILL);
                byteBuffer2.reset();
                iilll1M2773lL = iL1IiiMo2771lLi1LL.m2773lL(byteBuffer2);
            } catch (p043lLi1LL.I1I.p050il.iILLL1 unused) {
            }
            if (!(iilll1M2773lL instanceof p043lLi1LL.I1I.p049lIiI.IL1Iii)) {
                this.f4543ILil.trace("Closing due to wrong handshake");
                m2743L11I(new p043lLi1LL.I1I.p050il.I1I(MysqlErrorNumbers.ER_NO, "wrong http function"));
                return false;
            }
            p043lLi1LL.I1I.p049lIiI.IL1Iii iL1Iii3 = (p043lLi1LL.I1I.p049lIiI.IL1Iii) iilll1M2773lL;
            if (iL1IiiMo2771lLi1LL.ILil(iL1Iii3) == p043lLi1LL.I1I.p047L11I.ILil.MATCHED) {
                this.f2084llL1ii = iL1Iii3.IL1Iii();
                try {
                    m2738L11(iL1IiiMo2771lLi1LL.m2772il(iL1IiiMo2771lLi1LL.mo2763ILl(iL1Iii3, this.f2077IL.onWebsocketHandshakeReceivedAsServer(this, iL1IiiMo2771lLi1LL, iL1Iii3))));
                    this.f2086il = iL1IiiMo2771lLi1LL;
                    LL1IL(iL1Iii3);
                    return true;
                } catch (RuntimeException e5) {
                    this.f4543ILil.error("Closing due to internal server error", e5);
                    this.f2077IL.onWebsocketError(this, e5);
                    m2737IiL(e5);
                    return false;
                } catch (p043lLi1LL.I1I.p050il.I1I e6) {
                    this.f4543ILil.trace("Closing due to wrong handshake. Possible handshake rejection", (Throwable) e6);
                    m2743L11I(e6);
                    return false;
                }
            }
        }
        if (this.f2086il == null) {
            this.f4543ILil.trace("Closing due to protocol error: no draft matches");
            m2743L11I(new p043lLi1LL.I1I.p050il.I1I(MysqlErrorNumbers.ER_NO, "no draft matches"));
        }
        return false;
    }

    /* renamed from: L丨1l, reason: contains not printable characters */
    public void m2742L1l(Collection<iILLL1> collection) {
        m2757(collection);
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m2743L11I(p043lLi1LL.I1I.p050il.I1I i1i) {
        m2760(Lil(404));
        m2734ILl(i1i.getCloseCode(), i1i.getMessage(), false);
    }

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public boolean m2744LlLLL() {
        return this.f2081iILLL1;
    }

    public p043lLi1LL.I1I.p047L11I.IL iIi1() {
        return this.f2078IiL;
    }

    public InetSocketAddress iIlLiL() {
        return this.f2077IL.getRemoteSocketAddress(this);
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m2745iILLL1(int i, boolean z) {
        m2752lLi1LL(i, BuildConfig.FLAVOR, z);
    }

    /* renamed from: il丨l丨, reason: contains not printable characters */
    public void m2746ill() {
        this.f2083lIlii = System.nanoTime();
    }

    /* renamed from: l1IIi1丨, reason: contains not printable characters */
    public void m2747l1IIi1(p043lLi1LL.I1I.p047L11I.I1I i1i, ByteBuffer byteBuffer, boolean z) {
        m2757(this.f2086il.Ilil(i1i, byteBuffer, z));
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public void m2748lIiI() {
        if (this.f2078IiL == p043lLi1LL.I1I.p047L11I.IL.NOT_YET_CONNECTED) {
            m2745iILLL1(-1, true);
            return;
        }
        if (this.f2081iILLL1) {
            m2752lLi1LL(this.Lil.intValue(), this.f2076ILl, this.LlLI1.booleanValue());
            return;
        }
        if (this.f2086il.mo2766Ll1() == p043lLi1LL.I1I.p047L11I.IL1Iii.NONE) {
            m2745iILLL1(1000, true);
            return;
        }
        if (this.f2086il.mo2766Ll1() != p043lLi1LL.I1I.p047L11I.IL1Iii.ONEWAY) {
            m2745iILLL1(MysqlErrorNumbers.ER_CANT_CREATE_DB, true);
        } else if (this.ILL == lLi1LL.SERVER) {
            m2745iILLL1(MysqlErrorNumbers.ER_CANT_CREATE_DB, true);
        } else {
            m2745iILLL1(1000, true);
        }
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public boolean m2749lIII() {
        return this.f2078IiL == p043lLi1LL.I1I.p047L11I.IL.OPEN;
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public InetSocketAddress m2750lIlii() {
        return this.f2077IL.getLocalSocketAddress(this);
    }

    public void llI(byte[] bArr) {
        m2758LLlI1(ByteBuffer.wrap(bArr));
    }

    public boolean llliI() {
        return this.f2085lLi1LL instanceof p043lLi1LL.I1I.p044ILl.IL1Iii;
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public long m2751llL1ii() {
        return this.f2083lIlii;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005d A[Catch: all -> 0x0069, TryCatch #2 {, blocks: (B:3:0x0001, B:7:0x0009, B:11:0x0013, B:12:0x0017, B:14:0x001b, B:15:0x001e, B:17:0x0022, B:26:0x004d, B:30:0x0059, B:32:0x005d, B:33:0x0060, B:29:0x0054, B:20:0x0027, B:22:0x002d, B:24:0x0039, B:25:0x0041), top: B:43:0x0001, inners: #0, #1 }] */
    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void m2752lLi1LL(int r4, java.lang.String r5, boolean r6) {
        /*
            r3 = this;
            monitor-enter(r3)
            l丨Li1LL.I1I.L丨1丨1丨I.I丨L r0 = r3.f2078IiL     // Catch: java.lang.Throwable -> L69
            l丨Li1LL.I1I.L丨1丨1丨I.I丨L r1 = p043lLi1LL.I1I.p047L11I.IL.CLOSED     // Catch: java.lang.Throwable -> L69
            if (r0 != r1) goto L9
            monitor-exit(r3)
            return
        L9:
            l丨Li1LL.I1I.L丨1丨1丨I.I丨L r0 = r3.f2078IiL     // Catch: java.lang.Throwable -> L69
            l丨Li1LL.I1I.L丨1丨1丨I.I丨L r1 = p043lLi1LL.I1I.p047L11I.IL.OPEN     // Catch: java.lang.Throwable -> L69
            if (r0 != r1) goto L17
            r0 = 1006(0x3ee, float:1.41E-42)
            if (r4 != r0) goto L17
            l丨Li1LL.I1I.L丨1丨1丨I.I丨L r0 = p043lLi1LL.I1I.p047L11I.IL.CLOSING     // Catch: java.lang.Throwable -> L69
            r3.f2078IiL = r0     // Catch: java.lang.Throwable -> L69
        L17:
            java.nio.channels.SelectionKey r0 = r3.f4544Ilil     // Catch: java.lang.Throwable -> L69
            if (r0 == 0) goto L1e
            r0.cancel()     // Catch: java.lang.Throwable -> L69
        L1e:
            java.nio.channels.ByteChannel r0 = r3.f2085lLi1LL     // Catch: java.lang.Throwable -> L69
            if (r0 == 0) goto L4d
            r0.close()     // Catch: java.io.IOException -> L26 java.lang.Throwable -> L69
            goto L4d
        L26:
            r0 = move-exception
            java.lang.String r1 = r0.getMessage()     // Catch: java.lang.Throwable -> L69
            if (r1 == 0) goto L41
            java.lang.String r1 = r0.getMessage()     // Catch: java.lang.Throwable -> L69
            java.lang.String r2 = "Broken pipe"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L69
            if (r1 == 0) goto L41
            l丨Li1LL.I丨L.ILil r1 = r3.f4543ILil     // Catch: java.lang.Throwable -> L69
            java.lang.String r2 = "Caught IOException: Broken pipe during closeConnection()"
            r1.trace(r2, r0)     // Catch: java.lang.Throwable -> L69
            goto L4d
        L41:
            l丨Li1LL.I丨L.ILil r1 = r3.f4543ILil     // Catch: java.lang.Throwable -> L69
            java.lang.String r2 = "Exception during channel.close()"
            r1.error(r2, r0)     // Catch: java.lang.Throwable -> L69
            l丨Li1LL.I1I.l丨Li1LL r1 = r3.f2077IL     // Catch: java.lang.Throwable -> L69
            r1.onWebsocketError(r3, r0)     // Catch: java.lang.Throwable -> L69
        L4d:
            l丨Li1LL.I1I.l丨Li1LL r0 = r3.f2077IL     // Catch: java.lang.RuntimeException -> L53 java.lang.Throwable -> L69
            r0.onWebsocketClose(r3, r4, r5, r6)     // Catch: java.lang.RuntimeException -> L53 java.lang.Throwable -> L69
            goto L59
        L53:
            r4 = move-exception
            l丨Li1LL.I1I.l丨Li1LL r5 = r3.f2077IL     // Catch: java.lang.Throwable -> L69
            r5.onWebsocketError(r3, r4)     // Catch: java.lang.Throwable -> L69
        L59:
            l丨Li1LL.I1I.I丨iL.IL1Iii r4 = r3.f2086il     // Catch: java.lang.Throwable -> L69
            if (r4 == 0) goto L60
            r4.iIi1()     // Catch: java.lang.Throwable -> L69
        L60:
            r4 = 0
            r3.f2082lIiI = r4     // Catch: java.lang.Throwable -> L69
            l丨Li1LL.I1I.L丨1丨1丨I.I丨L r4 = p043lLi1LL.I1I.p047L11I.IL.CLOSED     // Catch: java.lang.Throwable -> L69
            r3.f2078IiL = r4     // Catch: java.lang.Throwable -> L69
            monitor-exit(r3)
            return
        L69:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p043lLi1LL.I1I.IL.m2752lLi1LL(int, java.lang.String, boolean):void");
    }

    @Override // p043lLi1LL.I1I.ILil
    public void sendFrame(iILLL1 iilll1) {
        m2757(Collections.singletonList(iilll1));
    }

    public String toString() {
        return super.toString();
    }

    /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void m2753iILLl() throws NullPointerException {
        p043lLi1LL.I1I.p046Ll1.L11I l11iOnPreparePing = this.f2077IL.onPreparePing(this);
        Objects.requireNonNull(l11iOnPreparePing, "onPreparePing(WebSocket) returned null. PingFrame to sent can't be null.");
        sendFrame(l11iOnPreparePing);
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public void m2754il(ByteBuffer byteBuffer) {
        this.f4543ILil.trace("process({}): ({})", Integer.valueOf(byteBuffer.remaining()), byteBuffer.remaining() > 1000 ? "too big to display" : new String(byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining()));
        if (this.f2078IiL != p043lLi1LL.I1I.p047L11I.IL.NOT_YET_CONNECTED) {
            if (this.f2078IiL == p043lLi1LL.I1I.p047L11I.IL.OPEN) {
                ILL(byteBuffer);
            }
        } else {
            if (!m2741Ll1(byteBuffer) || m27591() || m2756l()) {
                return;
            }
            if (byteBuffer.hasRemaining()) {
                ILL(byteBuffer);
            } else if (this.f2079Ll1.hasRemaining()) {
                ILL(this.f2079Ll1);
            }
        }
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public lLi1LL m2755lL() {
        return this.f2077IL;
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public boolean m2756l() {
        return this.f2078IiL == p043lLi1LL.I1I.p047L11I.IL.CLOSED;
    }

    /* renamed from: 丨丨, reason: contains not printable characters */
    public final void m2757(Collection<iILLL1> collection) {
        if (!m2749lIII()) {
            throw new C0163il();
        }
        if (collection == null) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList();
        for (iILLL1 iilll1 : collection) {
            this.f4543ILil.trace("send frame: {}", iilll1);
            arrayList.add(this.f2086il.mo2768iILLL1(iilll1));
        }
        m2738L11(arrayList);
    }

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public void m2758LLlI1(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("Cannot send 'null' data to a WebSocketImpl.");
        }
        m2757(this.f2086il.mo2767L11I(byteBuffer, this.ILL == lLi1LL.CLIENT));
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public boolean m27591() {
        return this.f2078IiL == p043lLi1LL.I1I.p047L11I.IL.CLOSING;
    }

    /* renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final void m2760(ByteBuffer byteBuffer) {
        this.f4543ILil.trace("write({}): {}", Integer.valueOf(byteBuffer.remaining()), byteBuffer.remaining() > 1000 ? "too big to display" : new String(byteBuffer.array()));
        this.f4542I1I.add(byteBuffer);
        this.f2077IL.onWriteDemand(this);
    }
}
