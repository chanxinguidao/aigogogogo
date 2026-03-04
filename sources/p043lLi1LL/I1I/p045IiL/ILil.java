package p043lLi1LL.I1I.p045IiL;

import com.google.android.flexbox.BuildConfig;
import com.mysql.jdbc.MysqlErrorNumbers;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import okhttp3.internal.ws.WebSocketProtocol;
import p043lLi1LL.I1I.IL;
import p043lLi1LL.I1I.p046Ll1.ILL;
import p043lLi1LL.I1I.p046Ll1.IiL;
import p043lLi1LL.I1I.p046Ll1.iILLL1;
import p043lLi1LL.I1I.p049lIiI.InterfaceC0162il;
import p043lLi1LL.I1I.p049lIiI.L11I;
import p043lLi1LL.I1I.p050il.I1I;
import p043lLi1LL.I1I.p050il.lLi1LL;

/* compiled from: Draft_6455.java */
/* loaded from: classes.dex */
public class ILil extends p043lLi1LL.I1I.p045IiL.IL1Iii {

    /* renamed from: I1I, reason: collision with root package name */
    public final p043lLi1LL.p052IL.ILil f4547I1I;
    public final Random ILL;

    /* renamed from: Ilil, reason: collision with root package name */
    public List<p043lLi1LL.I1I.ILL.ILil> f4548Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public p043lLi1LL.I1I.ILL.ILil f2087IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public iILLL1 f2088IiL;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public int f2089Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final List<ByteBuffer> f2090L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public List<p043lLi1LL.I1I.Lil.IL1Iii> f2091iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public p043lLi1LL.I1I.Lil.IL1Iii f2092lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public ByteBuffer f2093il;

    /* compiled from: Draft_6455.java */
    public class IL1Iii {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public int f4549IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public int f4550ILil;

        public IL1Iii(ILil iLil, int i, int i2) {
            this.f4549IL1Iii = i;
            this.f4550ILil = i2;
        }

        public final int I1I() {
            return this.f4549IL1Iii;
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public final int m2799IL() {
            return this.f4550ILil;
        }
    }

    public ILil() {
        this(Collections.emptyList());
    }

    @Override // p043lLi1LL.I1I.p045IiL.IL1Iii
    public List<iILLL1> I11li1(ByteBuffer byteBuffer) throws I1I {
        LinkedList linkedList;
        while (true) {
            linkedList = new LinkedList();
            if (this.f2093il == null) {
                break;
            }
            try {
                byteBuffer.mark();
                int iRemaining = byteBuffer.remaining();
                int iRemaining2 = this.f2093il.remaining();
                if (iRemaining2 > iRemaining) {
                    this.f2093il.put(byteBuffer.array(), byteBuffer.position(), iRemaining);
                    byteBuffer.position(byteBuffer.position() + iRemaining);
                    return Collections.emptyList();
                }
                this.f2093il.put(byteBuffer.array(), byteBuffer.position(), iRemaining2);
                byteBuffer.position(byteBuffer.position() + iRemaining2);
                linkedList.add(m2781LIl((ByteBuffer) this.f2093il.duplicate().position(0)));
                this.f2093il = null;
            } catch (p043lLi1LL.I1I.p050il.IL1Iii e) {
                int preferredSize = e.getPreferredSize();
                m2764IL(preferredSize);
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(preferredSize);
                this.f2093il.rewind();
                byteBufferAllocate.put(this.f2093il);
                this.f2093il = byteBufferAllocate;
            }
        }
        while (byteBuffer.hasRemaining()) {
            byteBuffer.mark();
            try {
                linkedList.add(m2781LIl(byteBuffer));
            } catch (p043lLi1LL.I1I.p050il.IL1Iii e2) {
                byteBuffer.reset();
                int preferredSize2 = e2.getPreferredSize();
                m2764IL(preferredSize2);
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(preferredSize2);
                this.f2093il = byteBufferAllocate2;
                byteBufferAllocate2.put(byteBuffer);
            }
        }
        return linkedList;
    }

    /* renamed from: I1L丨11L, reason: contains not printable characters */
    public final void m2774I1L11L(IL il, iILLL1 iilll1, p043lLi1LL.I1I.p047L11I.I1I i1i) throws I1I {
        p043lLi1LL.I1I.p047L11I.I1I i1i2 = p043lLi1LL.I1I.p047L11I.I1I.CONTINUOUS;
        if (i1i != i1i2) {
            m2793li11(iilll1);
        } else if (iilll1.Ilil()) {
            m2776ILLIi(il, iilll1);
        } else if (this.f2088IiL == null) {
            this.f4547I1I.error("Protocol error: Continuous frame sequence was not started.");
            throw new I1I(MysqlErrorNumbers.ER_NO, "Continuous frame sequence was not started.");
        }
        if (i1i == p043lLi1LL.I1I.p047L11I.I1I.TEXT && !p043lLi1LL.I1I.LlLI1.I1I.ILil(iilll1.mo2812lLi1LL())) {
            this.f4547I1I.error("Protocol error: Payload is not UTF8");
            throw new I1I(MysqlErrorNumbers.ER_DB_CREATE_EXISTS);
        }
        if (i1i != i1i2 || this.f2088IiL == null) {
            return;
        }
        m27971(iilll1.mo2812lLi1LL());
    }

    /* renamed from: IIi丨丨I, reason: contains not printable characters */
    public final int m2775IIiI(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() <= 125) {
            return 1;
        }
        return byteBuffer.remaining() <= 65535 ? 2 : 8;
    }

    @Override // p043lLi1LL.I1I.p045IiL.IL1Iii
    public p043lLi1LL.I1I.p047L11I.ILil IL1Iii(p043lLi1LL.I1I.p049lIiI.IL1Iii iL1Iii, L11I l11i) throws p043lLi1LL.I1I.p050il.iILLL1 {
        if (!I1I(l11i)) {
            this.f4547I1I.trace("acceptHandshakeAsClient - Missing/wrong upgrade or connection in handshake.");
            return p043lLi1LL.I1I.p047L11I.ILil.NOT_MATCHED;
        }
        if (!iL1Iii.Ilil("Sec-WebSocket-Key") || !l11i.Ilil("Sec-WebSocket-Accept")) {
            this.f4547I1I.trace("acceptHandshakeAsClient - Missing Sec-WebSocket-Key or Sec-WebSocket-Accept");
            return p043lLi1LL.I1I.p047L11I.ILil.NOT_MATCHED;
        }
        if (!m2795(iL1Iii.mo2821L11I("Sec-WebSocket-Key")).equals(l11i.mo2821L11I("Sec-WebSocket-Accept"))) {
            this.f4547I1I.trace("acceptHandshakeAsClient - Wrong key for Sec-WebSocket-Key.");
            return p043lLi1LL.I1I.p047L11I.ILil.NOT_MATCHED;
        }
        p043lLi1LL.I1I.p047L11I.ILil iLil = p043lLi1LL.I1I.p047L11I.ILil.NOT_MATCHED;
        String strMo2821L11I = l11i.mo2821L11I("Sec-WebSocket-Extensions");
        Iterator<p043lLi1LL.I1I.ILL.ILil> it = this.f4548Ilil.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            p043lLi1LL.I1I.ILL.ILil next = it.next();
            if (next.mo2730IL(strMo2821L11I)) {
                this.f2087IL = next;
                iLil = p043lLi1LL.I1I.p047L11I.ILil.MATCHED;
                this.f4547I1I.trace("acceptHandshakeAsClient - Matching extension found: {}", next);
                break;
            }
        }
        p043lLi1LL.I1I.p047L11I.ILil iLilLL1IL = LL1IL(l11i.mo2821L11I("Sec-WebSocket-Protocol"));
        p043lLi1LL.I1I.p047L11I.ILil iLil2 = p043lLi1LL.I1I.p047L11I.ILil.MATCHED;
        if (iLilLL1IL == iLil2 && iLil == iLil2) {
            return iLil2;
        }
        this.f4547I1I.trace("acceptHandshakeAsClient - No matching extension or protocol found.");
        return p043lLi1LL.I1I.p047L11I.ILil.NOT_MATCHED;
    }

    /* renamed from: ILL丨Ii, reason: contains not printable characters */
    public final void m2776ILLIi(IL il, iILLL1 iilll1) throws I1I {
        if (this.f2088IiL == null) {
            this.f4547I1I.trace("Protocol error: Previous continuous frame sequence not completed.");
            throw new I1I(MysqlErrorNumbers.ER_NO, "Continuous frame sequence was not started.");
        }
        m27971(iilll1.mo2812lLi1LL());
        m2786LlLLL();
        if (this.f2088IiL.I1I() == p043lLi1LL.I1I.p047L11I.I1I.TEXT) {
            ((IiL) this.f2088IiL).mo2813il(m2789ill());
            ((IiL) this.f2088IiL).mo2809IiL();
            try {
                il.m2755lL().onWebsocketMessage(il, p043lLi1LL.I1I.LlLI1.I1I.Ilil(this.f2088IiL.mo2812lLi1LL()));
            } catch (RuntimeException e) {
                m2792lliiI1(il, e);
            }
        } else if (this.f2088IiL.I1I() == p043lLi1LL.I1I.p047L11I.I1I.BINARY) {
            ((IiL) this.f2088IiL).mo2813il(m2789ill());
            ((IiL) this.f2088IiL).mo2809IiL();
            try {
                il.m2755lL().onWebsocketMessage(il, this.f2088IiL.mo2812lLi1LL());
            } catch (RuntimeException e2) {
                m2792lliiI1(il, e2);
            }
        }
        this.f2088IiL = null;
        m2791lIII();
    }

    @Override // p043lLi1LL.I1I.p045IiL.IL1Iii
    public p043lLi1LL.I1I.p047L11I.ILil ILil(p043lLi1LL.I1I.p049lIiI.IL1Iii iL1Iii) throws p043lLi1LL.I1I.p050il.iILLL1 {
        if (m2770lIlii(iL1Iii) != 13) {
            this.f4547I1I.trace("acceptHandshakeAsServer - Wrong websocket version.");
            return p043lLi1LL.I1I.p047L11I.ILil.NOT_MATCHED;
        }
        p043lLi1LL.I1I.p047L11I.ILil iLil = p043lLi1LL.I1I.p047L11I.ILil.NOT_MATCHED;
        String strMo2821L11I = iL1Iii.mo2821L11I("Sec-WebSocket-Extensions");
        Iterator<p043lLi1LL.I1I.ILL.ILil> it = this.f4548Ilil.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            p043lLi1LL.I1I.ILL.ILil next = it.next();
            if (next.ILil(strMo2821L11I)) {
                this.f2087IL = next;
                iLil = p043lLi1LL.I1I.p047L11I.ILil.MATCHED;
                this.f4547I1I.trace("acceptHandshakeAsServer - Matching extension found: {}", next);
                break;
            }
        }
        p043lLi1LL.I1I.p047L11I.ILil iLilLL1IL = LL1IL(iL1Iii.mo2821L11I("Sec-WebSocket-Protocol"));
        p043lLi1LL.I1I.p047L11I.ILil iLil2 = p043lLi1LL.I1I.p047L11I.ILil.MATCHED;
        if (iLilLL1IL == iLil2 && iLil == iLil2) {
            return iLil2;
        }
        this.f4547I1I.trace("acceptHandshakeAsServer - No matching extension or protocol found.");
        return p043lLi1LL.I1I.p047L11I.ILil.NOT_MATCHED;
    }

    @Override // p043lLi1LL.I1I.p045IiL.IL1Iii
    /* renamed from: IL丨丨l */
    public p043lLi1LL.I1I.p049lIiI.I1I mo2763ILl(p043lLi1LL.I1I.p049lIiI.IL1Iii iL1Iii, InterfaceC0162il interfaceC0162il) throws p043lLi1LL.I1I.p050il.iILLL1 {
        interfaceC0162il.I1I("Upgrade", "websocket");
        interfaceC0162il.I1I("Connection", iL1Iii.mo2821L11I("Connection"));
        String strMo2821L11I = iL1Iii.mo2821L11I("Sec-WebSocket-Key");
        if (strMo2821L11I == null) {
            throw new p043lLi1LL.I1I.p050il.iILLL1("missing Sec-WebSocket-Key");
        }
        interfaceC0162il.I1I("Sec-WebSocket-Accept", m2795(strMo2821L11I));
        if (m2790l1IIi1().mo2731IiL().length() != 0) {
            interfaceC0162il.I1I("Sec-WebSocket-Extensions", m2790l1IIi1().mo2731IiL());
        }
        if (m2798() != null && m2798().ILil().length() != 0) {
            interfaceC0162il.I1I("Sec-WebSocket-Protocol", m2798().ILil());
        }
        interfaceC0162il.mo2823IiL("Web Socket Protocol Handshake");
        interfaceC0162il.I1I("Server", "TooTallNate Java-WebSocket");
        interfaceC0162il.I1I("Date", m2783LlIl());
        return interfaceC0162il;
    }

    /* renamed from: I丨, reason: contains not printable characters */
    public final IL1Iii m2777I(ByteBuffer byteBuffer, p043lLi1LL.I1I.p047L11I.I1I i1i, int i, int i2, int i3) throws p043lLi1LL.I1I.p050il.IiL, lLi1LL, p043lLi1LL.I1I.p050il.IL1Iii {
        int i4;
        int iIntValue;
        if (i1i == p043lLi1LL.I1I.p047L11I.I1I.PING || i1i == p043lLi1LL.I1I.p047L11I.I1I.PONG || i1i == p043lLi1LL.I1I.p047L11I.I1I.CLOSING) {
            this.f4547I1I.trace("Invalid frame: more than 125 octets");
            throw new lLi1LL("more than 125 octets");
        }
        if (i == 126) {
            i4 = i3 + 2;
            m2784LlLiLL(i2, i4);
            iIntValue = new BigInteger(new byte[]{0, byteBuffer.get(), byteBuffer.get()}).intValue();
        } else {
            i4 = i3 + 8;
            m2784LlLiLL(i2, i4);
            byte[] bArr = new byte[8];
            for (int i5 = 0; i5 < 8; i5++) {
                bArr[i5] = byteBuffer.get();
            }
            long jLongValue = new BigInteger(bArr).longValue();
            iI(jLongValue);
            iIntValue = (int) jLongValue;
        }
        return new IL1Iii(this, iIntValue, i4);
    }

    /* renamed from: I丨Ii, reason: contains not printable characters */
    public final byte m2778IIi(boolean z) {
        return z ? (byte) -128 : (byte) 0;
    }

    @Override // p043lLi1LL.I1I.p045IiL.IL1Iii
    /* renamed from: I丨iL */
    public List<iILLL1> mo2765IiL(String str, boolean z) {
        ILL ill = new ILL();
        ill.mo2813il(ByteBuffer.wrap(p043lLi1LL.I1I.LlLI1.I1I.m2801lLi1LL(str)));
        ill.m2815ILl(z);
        try {
            ill.mo2809IiL();
            return Collections.singletonList(ill);
        } catch (I1I e) {
            throw new p043lLi1LL.I1I.p050il.L11I(e);
        }
    }

    /* renamed from: L11丨, reason: contains not printable characters */
    public final byte m2779L11(int i) {
        if (i == 1) {
            return (byte) 64;
        }
        if (i == 2) {
            return (byte) 32;
        }
        return i == 3 ? (byte) 16 : (byte) 0;
    }

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final ByteBuffer m2780L111(iILLL1 iilll1) {
        ByteBuffer byteBufferMo2812lLi1LL = iilll1.mo2812lLi1LL();
        int i = 0;
        boolean z = this.f4545IL1Iii == p043lLi1LL.I1I.p047L11I.lLi1LL.CLIENT;
        int iM2775IIiI = m2775IIiI(byteBufferMo2812lLi1LL);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((iM2775IIiI > 1 ? iM2775IIiI + 1 : iM2775IIiI) + 1 + (z ? 4 : 0) + byteBufferMo2812lLi1LL.remaining());
        byte bM2796LLlI1 = (byte) (m2796LLlI1(iilll1.I1I()) | ((byte) (iilll1.Ilil() ? -128 : 0)));
        if (iilll1.IL1Iii()) {
            bM2796LLlI1 = (byte) (bM2796LLlI1 | m2779L11(1));
        }
        if (iilll1.ILil()) {
            bM2796LLlI1 = (byte) (bM2796LLlI1 | m2779L11(2));
        }
        if (iilll1.mo2816IL()) {
            bM2796LLlI1 = (byte) (m2779L11(3) | bM2796LLlI1);
        }
        byteBufferAllocate.put(bM2796LLlI1);
        byte[] bArrI1 = i1(byteBufferMo2812lLi1LL.remaining(), iM2775IIiI);
        if (iM2775IIiI == 1) {
            byteBufferAllocate.put((byte) (bArrI1[0] | m2778IIi(z)));
        } else if (iM2775IIiI == 2) {
            byteBufferAllocate.put((byte) (m2778IIi(z) | 126));
            byteBufferAllocate.put(bArrI1);
        } else {
            if (iM2775IIiI != 8) {
                throw new IllegalStateException("Size representation not supported/specified");
            }
            byteBufferAllocate.put((byte) (m2778IIi(z) | 127));
            byteBufferAllocate.put(bArrI1);
        }
        if (z) {
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
            byteBufferAllocate2.putInt(this.ILL.nextInt());
            byteBufferAllocate.put(byteBufferAllocate2.array());
            while (byteBufferMo2812lLi1LL.hasRemaining()) {
                byteBufferAllocate.put((byte) (byteBufferMo2812lLi1LL.get() ^ byteBufferAllocate2.get(i % 4)));
                i++;
            }
        } else {
            byteBufferAllocate.put(byteBufferMo2812lLi1LL);
            byteBufferMo2812lLi1LL.flip();
        }
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    /* renamed from: LI丨l, reason: contains not printable characters */
    public final iILLL1 m2781LIl(ByteBuffer byteBuffer) throws I1I, p043lLi1LL.I1I.p050il.IL1Iii {
        if (byteBuffer == null) {
            throw new IllegalArgumentException();
        }
        int iRemaining = byteBuffer.remaining();
        int iM2799IL = 2;
        m2784LlLiLL(iRemaining, 2);
        byte b = byteBuffer.get();
        boolean z = (b >> 8) != 0;
        boolean z2 = (b & 64) != 0;
        boolean z3 = (b & 32) != 0;
        boolean z4 = (b & 16) != 0;
        byte b2 = byteBuffer.get();
        boolean z5 = (b2 & (-128)) != 0;
        int iI1I = (byte) (b2 & 127);
        p043lLi1LL.I1I.p047L11I.I1I i1iM2788ili11 = m2788ili11((byte) (b & 15));
        if (iI1I < 0 || iI1I > 125) {
            IL1Iii iL1IiiM2777I = m2777I(byteBuffer, i1iM2788ili11, iI1I, iRemaining, 2);
            iI1I = iL1IiiM2777I.I1I();
            iM2799IL = iL1IiiM2777I.m2799IL();
        }
        iI(iI1I);
        m2784LlLiLL(iRemaining, iM2799IL + (z5 ? 4 : 0) + iI1I);
        m2764IL(iI1I);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iI1I);
        if (z5) {
            byte[] bArr = new byte[4];
            byteBuffer.get(bArr);
            for (int i = 0; i < iI1I; i++) {
                byteBufferAllocate.put((byte) (byteBuffer.get() ^ bArr[i % 4]));
            }
        } else {
            byteBufferAllocate.put(byteBuffer.array(), byteBuffer.position(), byteBufferAllocate.limit());
            byteBuffer.position(byteBuffer.position() + byteBufferAllocate.limit());
        }
        IiL iiLM2814iILLL1 = IiL.m2814iILLL1(i1iM2788ili11);
        iiLM2814iILLL1.m2818L11I(z);
        iiLM2814iILLL1.ILL(z2);
        iiLM2814iILLL1.m2817Ll1(z3);
        iiLM2814iILLL1.m2819lIiI(z4);
        byteBufferAllocate.flip();
        iiLM2814iILLL1.mo2813il(byteBufferAllocate);
        m2790l1IIi1().mo2733lLi1LL(iiLM2814iILLL1);
        m2790l1IIi1().I1I(iiLM2814iILLL1);
        if (this.f4547I1I.isTraceEnabled()) {
            this.f4547I1I.trace("afterDecoding({}): {}", Integer.valueOf(iiLM2814iILLL1.mo2812lLi1LL().remaining()), iiLM2814iILLL1.mo2812lLi1LL().remaining() > 1000 ? "too big to display" : new String(iiLM2814iILLL1.mo2812lLi1LL().array()));
        }
        iiLM2814iILLL1.mo2809IiL();
        return iiLM2814iILLL1;
    }

    /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public int m2782LIll() {
        return this.f2089Ll1;
    }

    public final p043lLi1LL.I1I.p047L11I.ILil LL1IL(String str) {
        for (p043lLi1LL.I1I.Lil.IL1Iii iL1Iii : this.f2091iILLL1) {
            if (iL1Iii.I1I(str)) {
                this.f2092lLi1LL = iL1Iii;
                this.f4547I1I.trace("acceptHandshake - Matching protocol found: {}", iL1Iii);
                return p043lLi1LL.I1I.p047L11I.ILil.MATCHED;
            }
        }
        return p043lLi1LL.I1I.p047L11I.ILil.NOT_MATCHED;
    }

    public final void LLL(IL il, iILLL1 iilll1) {
        try {
            il.m2755lL().onWebsocketMessage(il, iilll1.mo2812lLi1LL());
        } catch (RuntimeException e) {
            m2792lliiI1(il, e);
        }
    }

    @Override // p043lLi1LL.I1I.p045IiL.IL1Iii
    public void Lil(IL il, iILLL1 iilll1) throws I1I {
        p043lLi1LL.I1I.p047L11I.I1I I1I2 = iilll1.I1I();
        if (I1I2 == p043lLi1LL.I1I.p047L11I.I1I.CLOSING) {
            m2787iI1iI(il, iilll1);
            return;
        }
        if (I1I2 == p043lLi1LL.I1I.p047L11I.I1I.PING) {
            il.m2755lL().onWebsocketPing(il, iilll1);
            return;
        }
        if (I1I2 == p043lLi1LL.I1I.p047L11I.I1I.PONG) {
            il.m2746ill();
            il.m2755lL().onWebsocketPong(il, iilll1);
            return;
        }
        if (!iilll1.Ilil() || I1I2 == p043lLi1LL.I1I.p047L11I.I1I.CONTINUOUS) {
            m2774I1L11L(il, iilll1, I1I2);
            return;
        }
        if (this.f2088IiL != null) {
            this.f4547I1I.error("Protocol error: Continuous frame sequence not completed.");
            throw new I1I(MysqlErrorNumbers.ER_NO, "Continuous frame sequence not completed.");
        }
        if (I1I2 == p043lLi1LL.I1I.p047L11I.I1I.TEXT) {
            iIilII1(il, iilll1);
        } else if (I1I2 == p043lLi1LL.I1I.p047L11I.I1I.BINARY) {
            LLL(il, iilll1);
        } else {
            this.f4547I1I.error("non control or continious frame expected");
            throw new I1I(MysqlErrorNumbers.ER_NO, "non control or continious frame expected");
        }
    }

    /* renamed from: LlIl丨, reason: contains not printable characters */
    public final String m2783LlIl() {
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat.format(calendar.getTime());
    }

    /* renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final void m2784LlLiLL(int i, int i2) throws p043lLi1LL.I1I.p050il.IL1Iii {
        if (i >= i2) {
            return;
        }
        this.f4547I1I.trace("Incomplete frame: maxpacketsize < realpacketsize");
        throw new p043lLi1LL.I1I.p050il.IL1Iii(i2);
    }

    @Override // p043lLi1LL.I1I.p045IiL.IL1Iii
    /* renamed from: Ll丨1 */
    public p043lLi1LL.I1I.p047L11I.IL1Iii mo2766Ll1() {
        return p043lLi1LL.I1I.p047L11I.IL1Iii.TWOWAY;
    }

    /* renamed from: L丨1l, reason: contains not printable characters */
    public List<p043lLi1LL.I1I.ILL.ILil> m2785L1l() {
        return this.f4548Ilil;
    }

    @Override // p043lLi1LL.I1I.p045IiL.IL1Iii
    /* renamed from: L丨1丨1丨I */
    public List<iILLL1> mo2767L11I(ByteBuffer byteBuffer, boolean z) {
        p043lLi1LL.I1I.p046Ll1.IL1Iii iL1Iii = new p043lLi1LL.I1I.p046Ll1.IL1Iii();
        iL1Iii.mo2813il(byteBuffer);
        iL1Iii.m2815ILl(z);
        try {
            iL1Iii.mo2809IiL();
            return Collections.singletonList(iL1Iii);
        } catch (I1I e) {
            throw new p043lLi1LL.I1I.p050il.L11I(e);
        }
    }

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m2786LlLLL() throws p043lLi1LL.I1I.p050il.IiL {
        long jLlI = llI();
        if (jLlI <= this.f2089Ll1) {
            return;
        }
        m2791lIII();
        this.f4547I1I.trace("Payload limit reached. Allowed: {} Current: {}", Integer.valueOf(this.f2089Ll1), Long.valueOf(jLlI));
        throw new p043lLi1LL.I1I.p050il.IiL(this.f2089Ll1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ILil.class != obj.getClass()) {
            return false;
        }
        ILil iLil = (ILil) obj;
        if (this.f2089Ll1 != iLil.m2782LIll()) {
            return false;
        }
        p043lLi1LL.I1I.ILL.ILil iLil2 = this.f2087IL;
        if (iLil2 == null ? iLil.m2790l1IIi1() != null : !iLil2.equals(iLil.m2790l1IIi1())) {
            return false;
        }
        p043lLi1LL.I1I.Lil.IL1Iii iL1Iii = this.f2092lLi1LL;
        p043lLi1LL.I1I.Lil.IL1Iii iL1IiiM2798 = iLil.m2798();
        return iL1Iii != null ? iL1Iii.equals(iL1IiiM2798) : iL1IiiM2798 == null;
    }

    public int hashCode() {
        p043lLi1LL.I1I.ILL.ILil iLil = this.f2087IL;
        int iHashCode = (iLil != null ? iLil.hashCode() : 0) * 31;
        p043lLi1LL.I1I.Lil.IL1Iii iL1Iii = this.f2092lLi1LL;
        int iHashCode2 = (iHashCode + (iL1Iii != null ? iL1Iii.hashCode() : 0)) * 31;
        int i = this.f2089Ll1;
        return iHashCode2 + (i ^ (i >>> 32));
    }

    public final byte[] i1(long j, int i) {
        byte[] bArr = new byte[i];
        int i2 = (i * 8) - 8;
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) (j >>> (i2 - (i3 * 8)));
        }
        return bArr;
    }

    public final void iI(long j) throws p043lLi1LL.I1I.p050il.IiL {
        if (j > 2147483647L) {
            this.f4547I1I.trace("Limit exedeed: Payloadsize is to big...");
            throw new p043lLi1LL.I1I.p050il.IiL("Payloadsize is to big...");
        }
        int i = this.f2089Ll1;
        if (j > i) {
            this.f4547I1I.trace("Payload limit reached. Allowed: {} Current: {}", Integer.valueOf(i), Long.valueOf(j));
            throw new p043lLi1LL.I1I.p050il.IiL("Payload limit reached.", this.f2089Ll1);
        }
        if (j >= 0) {
            return;
        }
        this.f4547I1I.trace("Limit underflow: Payloadsize is to little...");
        throw new p043lLi1LL.I1I.p050il.IiL("Payloadsize is to little...");
    }

    /* renamed from: iI1i丨I, reason: contains not printable characters */
    public final void m2787iI1iI(IL il, iILLL1 iilll1) {
        int iLil;
        String strLlLI1;
        if (iilll1 instanceof p043lLi1LL.I1I.p046Ll1.ILil) {
            p043lLi1LL.I1I.p046Ll1.ILil iLil2 = (p043lLi1LL.I1I.p046Ll1.ILil) iilll1;
            iLil = iLil2.Lil();
            strLlLI1 = iLil2.LlLI1();
        } else {
            iLil = 1005;
            strLlLI1 = BuildConfig.FLAVOR;
        }
        if (il.iIi1() == p043lLi1LL.I1I.p047L11I.IL.CLOSING) {
            il.m2752lLi1LL(iLil, strLlLI1, true);
        } else if (mo2766Ll1() == p043lLi1LL.I1I.p047L11I.IL1Iii.TWOWAY) {
            il.I1I(iLil, strLlLI1, true);
        } else {
            il.m2734ILl(iLil, strLlLI1, false);
        }
    }

    @Override // p043lLi1LL.I1I.p045IiL.IL1Iii
    public void iIi1() {
        this.f2093il = null;
        p043lLi1LL.I1I.ILL.ILil iLil = this.f2087IL;
        if (iLil != null) {
            iLil.reset();
        }
        this.f2087IL = new p043lLi1LL.I1I.ILL.IL1Iii();
        this.f2092lLi1LL = null;
    }

    public final void iIilII1(IL il, iILLL1 iilll1) throws I1I {
        try {
            il.m2755lL().onWebsocketMessage(il, p043lLi1LL.I1I.LlLI1.I1I.Ilil(iilll1.mo2812lLi1LL()));
        } catch (RuntimeException e) {
            m2792lliiI1(il, e);
        }
    }

    @Override // p043lLi1LL.I1I.p045IiL.IL1Iii
    /* renamed from: iI丨LLL1 */
    public ByteBuffer mo2768iILLL1(iILLL1 iilll1) {
        m2790l1IIi1().Ilil(iilll1);
        if (this.f4547I1I.isTraceEnabled()) {
            this.f4547I1I.trace("afterEnconding({}): {}", Integer.valueOf(iilll1.mo2812lLi1LL().remaining()), iilll1.mo2812lLi1LL().remaining() > 1000 ? "too big to display" : new String(iilll1.mo2812lLi1LL().array()));
        }
        return m2780L111(iilll1);
    }

    /* renamed from: ili丨11, reason: contains not printable characters */
    public final p043lLi1LL.I1I.p047L11I.I1I m2788ili11(byte b) throws lLi1LL {
        if (b == 0) {
            return p043lLi1LL.I1I.p047L11I.I1I.CONTINUOUS;
        }
        if (b == 1) {
            return p043lLi1LL.I1I.p047L11I.I1I.TEXT;
        }
        if (b == 2) {
            return p043lLi1LL.I1I.p047L11I.I1I.BINARY;
        }
        switch (b) {
            case 8:
                return p043lLi1LL.I1I.p047L11I.I1I.CLOSING;
            case 9:
                return p043lLi1LL.I1I.p047L11I.I1I.PING;
            case 10:
                return p043lLi1LL.I1I.p047L11I.I1I.PONG;
            default:
                throw new lLi1LL("Unknown opcode " + ((int) b));
        }
    }

    /* renamed from: il丨l丨, reason: contains not printable characters */
    public final ByteBuffer m2789ill() throws p043lLi1LL.I1I.p050il.IiL {
        ByteBuffer byteBufferAllocate;
        synchronized (this.f2090L11I) {
            long jLimit = 0;
            while (this.f2090L11I.iterator().hasNext()) {
                jLimit += r1.next().limit();
            }
            m2786LlLLL();
            byteBufferAllocate = ByteBuffer.allocate((int) jLimit);
            Iterator<ByteBuffer> it = this.f2090L11I.iterator();
            while (it.hasNext()) {
                byteBufferAllocate.put(it.next());
            }
        }
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    /* renamed from: l1IIi1丨, reason: contains not printable characters */
    public p043lLi1LL.I1I.ILL.ILil m2790l1IIi1() {
        return this.f2087IL;
    }

    @Override // p043lLi1LL.I1I.p045IiL.IL1Iii
    /* renamed from: lIi丨I */
    public p043lLi1LL.I1I.p049lIiI.ILil mo2769lIiI(p043lLi1LL.I1I.p049lIiI.ILil iLil) {
        iLil.I1I("Upgrade", "websocket");
        iLil.I1I("Connection", "Upgrade");
        byte[] bArr = new byte[16];
        this.ILL.nextBytes(bArr);
        iLil.I1I("Sec-WebSocket-Key", p043lLi1LL.I1I.LlLI1.IL1Iii.m2805iILLL1(bArr));
        iLil.I1I("Sec-WebSocket-Version", "13");
        StringBuilder sb = new StringBuilder();
        for (p043lLi1LL.I1I.ILL.ILil iLil2 : this.f4548Ilil) {
            if (iLil2.mo2732iILLL1() != null && iLil2.mo2732iILLL1().length() != 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(iLil2.mo2732iILLL1());
            }
        }
        if (sb.length() != 0) {
            iLil.I1I("Sec-WebSocket-Extensions", sb.toString());
        }
        StringBuilder sb2 = new StringBuilder();
        for (p043lLi1LL.I1I.Lil.IL1Iii iL1Iii : this.f2091iILLL1) {
            if (iL1Iii.ILil().length() != 0) {
                if (sb2.length() > 0) {
                    sb2.append(", ");
                }
                sb2.append(iL1Iii.ILil());
            }
        }
        if (sb2.length() != 0) {
            iLil.I1I("Sec-WebSocket-Protocol", sb2.toString());
        }
        return iLil;
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public final void m2791lIII() {
        synchronized (this.f2090L11I) {
            this.f2090L11I.clear();
        }
    }

    public final long llI() {
        long jLimit;
        synchronized (this.f2090L11I) {
            jLimit = 0;
            while (this.f2090L11I.iterator().hasNext()) {
                jLimit += r1.next().limit();
            }
        }
        return jLimit;
    }

    @Override // p043lLi1LL.I1I.p045IiL.IL1Iii
    /* renamed from: l丨Li1LL */
    public p043lLi1LL.I1I.p045IiL.IL1Iii mo2771lLi1LL() {
        ArrayList arrayList = new ArrayList();
        Iterator<p043lLi1LL.I1I.ILL.ILil> it = m2785L1l().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().IL1Iii());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<p043lLi1LL.I1I.Lil.IL1Iii> it2 = m2794iILLl().iterator();
        while (it2.hasNext()) {
            arrayList2.add(it2.next().IL1Iii());
        }
        return new ILil(arrayList, arrayList2, this.f2089Ll1);
    }

    /* renamed from: l丨liiI1, reason: contains not printable characters */
    public final void m2792lliiI1(IL il, RuntimeException runtimeException) {
        this.f4547I1I.error("Runtime exception during onWebsocketMessage", runtimeException);
        il.m2755lL().onWebsocketError(il, runtimeException);
    }

    /* renamed from: l丨丨i11, reason: contains not printable characters */
    public final void m2793li11(iILLL1 iilll1) throws I1I {
        if (this.f2088IiL != null) {
            this.f4547I1I.trace("Protocol error: Previous continuous frame sequence not completed.");
            throw new I1I(MysqlErrorNumbers.ER_NO, "Previous continuous frame sequence not completed.");
        }
        this.f2088IiL = iilll1;
        m27971(iilll1.mo2812lLi1LL());
        m2786LlLLL();
    }

    @Override // p043lLi1LL.I1I.p045IiL.IL1Iii
    public String toString() {
        String string = super.toString();
        if (m2790l1IIi1() != null) {
            string = string + " extension: " + m2790l1IIi1().toString();
        }
        if (m2798() != null) {
            string = string + " protocol: " + m2798().toString();
        }
        return string + " max frame size: " + this.f2089Ll1;
    }

    /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public List<p043lLi1LL.I1I.Lil.IL1Iii> m2794iILLl() {
        return this.f2091iILLL1;
    }

    /* renamed from: 丨丨, reason: contains not printable characters */
    public final String m2795(String str) throws NoSuchAlgorithmException {
        try {
            return p043lLi1LL.I1I.LlLI1.IL1Iii.m2805iILLL1(MessageDigest.getInstance("SHA1").digest((str.trim() + WebSocketProtocol.ACCEPT_MAGIC).getBytes()));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final byte m2796LLlI1(p043lLi1LL.I1I.p047L11I.I1I i1i) {
        if (i1i == p043lLi1LL.I1I.p047L11I.I1I.CONTINUOUS) {
            return (byte) 0;
        }
        if (i1i == p043lLi1LL.I1I.p047L11I.I1I.TEXT) {
            return (byte) 1;
        }
        if (i1i == p043lLi1LL.I1I.p047L11I.I1I.BINARY) {
            return (byte) 2;
        }
        if (i1i == p043lLi1LL.I1I.p047L11I.I1I.CLOSING) {
            return (byte) 8;
        }
        if (i1i == p043lLi1LL.I1I.p047L11I.I1I.PING) {
            return (byte) 9;
        }
        if (i1i == p043lLi1LL.I1I.p047L11I.I1I.PONG) {
            return (byte) 10;
        }
        throw new IllegalArgumentException("Don't know how to handle " + i1i.toString());
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m27971(ByteBuffer byteBuffer) {
        synchronized (this.f2090L11I) {
            this.f2090L11I.add(byteBuffer);
        }
    }

    /* renamed from: 丨丨丨丨, reason: contains not printable characters */
    public p043lLi1LL.I1I.Lil.IL1Iii m2798() {
        return this.f2092lLi1LL;
    }

    public ILil(List<p043lLi1LL.I1I.ILL.ILil> list) {
        this(list, Collections.singletonList(new p043lLi1LL.I1I.Lil.ILil(BuildConfig.FLAVOR)));
    }

    public ILil(List<p043lLi1LL.I1I.ILL.ILil> list, List<p043lLi1LL.I1I.Lil.IL1Iii> list2) {
        this(list, list2, Integer.MAX_VALUE);
    }

    public ILil(List<p043lLi1LL.I1I.ILL.ILil> list, List<p043lLi1LL.I1I.Lil.IL1Iii> list2, int i) {
        this.f4547I1I = p043lLi1LL.p052IL.I1I.m2907L11I(ILil.class);
        this.f2087IL = new p043lLi1LL.I1I.ILL.IL1Iii();
        this.ILL = new Random();
        if (list != null && list2 != null && i >= 1) {
            this.f4548Ilil = new ArrayList(list.size());
            this.f2091iILLL1 = new ArrayList(list2.size());
            boolean z = false;
            this.f2090L11I = new ArrayList();
            Iterator<p043lLi1LL.I1I.ILL.ILil> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().getClass().equals(p043lLi1LL.I1I.ILL.IL1Iii.class)) {
                    z = true;
                }
            }
            this.f4548Ilil.addAll(list);
            if (!z) {
                List<p043lLi1LL.I1I.ILL.ILil> list3 = this.f4548Ilil;
                list3.add(list3.size(), this.f2087IL);
            }
            this.f2091iILLL1.addAll(list2);
            this.f2089Ll1 = i;
            return;
        }
        throw new IllegalArgumentException();
    }
}
