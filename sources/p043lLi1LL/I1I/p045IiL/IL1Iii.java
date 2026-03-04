package p043lLi1LL.I1I.p045IiL;

import com.google.android.flexbox.BuildConfig;
import com.mysql.jdbc.MysqlErrorNumbers;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p043lLi1LL.I1I.p046Ll1.ILL;
import p043lLi1LL.I1I.p046Ll1.IiL;
import p043lLi1LL.I1I.p047L11I.I1I;
import p043lLi1LL.I1I.p047L11I.lLi1LL;
import p043lLi1LL.I1I.p049lIiI.IL;
import p043lLi1LL.I1I.p049lIiI.InterfaceC0162il;
import p043lLi1LL.I1I.p049lIiI.L11I;
import p043lLi1LL.I1I.p050il.ILil;
import p043lLi1LL.I1I.p050il.iILLL1;

/* compiled from: Draft.java */
/* loaded from: classes.dex */
public abstract class IL1Iii {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public lLi1LL f4545IL1Iii = null;

    /* renamed from: ILil, reason: collision with root package name */
    public I1I f4546ILil = null;

    public static p043lLi1LL.I1I.p049lIiI.I1I I11L(ByteBuffer byteBuffer, lLi1LL lli1ll) throws iILLL1 {
        String strM2761llL1ii = m2761llL1ii(byteBuffer);
        if (strM2761llL1ii == null) {
            throw new ILil(byteBuffer.capacity() + 128);
        }
        String[] strArrSplit = strM2761llL1ii.split(" ", 3);
        if (strArrSplit.length != 3) {
            throw new iILLL1();
        }
        p043lLi1LL.I1I.p049lIiI.I1I i1iLlliI = lli1ll == lLi1LL.CLIENT ? llliI(strArrSplit, strM2761llL1ii) : m2762l(strArrSplit, strM2761llL1ii);
        String strM2761llL1ii2 = m2761llL1ii(byteBuffer);
        while (strM2761llL1ii2 != null && strM2761llL1ii2.length() > 0) {
            String[] strArrSplit2 = strM2761llL1ii2.split(":", 2);
            if (strArrSplit2.length != 2) {
                throw new iILLL1("not an http header");
            }
            if (i1iLlliI.Ilil(strArrSplit2[0])) {
                i1iLlliI.I1I(strArrSplit2[0], i1iLlliI.mo2821L11I(strArrSplit2[0]) + "; " + strArrSplit2[1].replaceFirst("^ +", BuildConfig.FLAVOR));
            } else {
                i1iLlliI.I1I(strArrSplit2[0], strArrSplit2[1].replaceFirst("^ +", BuildConfig.FLAVOR));
            }
            strM2761llL1ii2 = m2761llL1ii(byteBuffer);
        }
        if (strM2761llL1ii2 != null) {
            return i1iLlliI;
        }
        throw new ILil();
    }

    public static ByteBuffer LlLI1(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        byte b = 48;
        while (byteBuffer.hasRemaining()) {
            byte b2 = byteBuffer.get();
            byteBufferAllocate.put(b2);
            if (b == 13 && b2 == 10) {
                byteBufferAllocate.limit(byteBufferAllocate.position() - 2);
                byteBufferAllocate.position(0);
                return byteBufferAllocate;
            }
            b = b2;
        }
        byteBuffer.position(byteBuffer.position() - byteBufferAllocate.position());
        return null;
    }

    public static p043lLi1LL.I1I.p049lIiI.I1I llliI(String[] strArr, String str) throws iILLL1 {
        if (!"101".equals(strArr[1])) {
            throw new iILLL1(String.format("Invalid status code received: %s Status line: %s", strArr[1], str));
        }
        if (!"HTTP/1.1".equalsIgnoreCase(strArr[0])) {
            throw new iILLL1(String.format("Invalid status line received: %s Status line: %s", strArr[0], str));
        }
        p043lLi1LL.I1I.p049lIiI.lLi1LL lli1ll = new p043lLi1LL.I1I.p049lIiI.lLi1LL();
        lli1ll.mo2824lLi1LL(Short.parseShort(strArr[1]));
        lli1ll.mo2823IiL(strArr[2]);
        return lli1ll;
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public static String m2761llL1ii(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferLlLI1 = LlLI1(byteBuffer);
        if (byteBufferLlLI1 == null) {
            return null;
        }
        return p043lLi1LL.I1I.LlLI1.I1I.m2800IL(byteBufferLlLI1.array(), 0, byteBufferLlLI1.limit());
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public static p043lLi1LL.I1I.p049lIiI.I1I m2762l(String[] strArr, String str) throws iILLL1 {
        if (!"GET".equalsIgnoreCase(strArr[0])) {
            throw new iILLL1(String.format("Invalid request method received: %s Status line: %s", strArr[0], str));
        }
        if (!"HTTP/1.1".equalsIgnoreCase(strArr[2])) {
            throw new iILLL1(String.format("Invalid status line received: %s Status line: %s", strArr[2], str));
        }
        IL il = new IL();
        il.mo2820iILLL1(strArr[1]);
        return il;
    }

    public abstract List<p043lLi1LL.I1I.p046Ll1.iILLL1> I11li1(ByteBuffer byteBuffer) throws p043lLi1LL.I1I.p050il.I1I;

    public boolean I1I(p043lLi1LL.I1I.p049lIiI.iILLL1 iilll1) {
        return iilll1.mo2821L11I("Upgrade").equalsIgnoreCase("websocket") && iilll1.mo2821L11I("Connection").toLowerCase(Locale.ENGLISH).contains("upgrade");
    }

    public abstract p043lLi1LL.I1I.p047L11I.ILil IL1Iii(p043lLi1LL.I1I.p049lIiI.IL1Iii iL1Iii, L11I l11i) throws iILLL1;

    public List<ByteBuffer> ILL(p043lLi1LL.I1I.p049lIiI.iILLL1 iilll1, boolean z) {
        StringBuilder sb = new StringBuilder(100);
        if (iilll1 instanceof p043lLi1LL.I1I.p049lIiI.IL1Iii) {
            sb.append("GET ");
            sb.append(((p043lLi1LL.I1I.p049lIiI.IL1Iii) iilll1).IL1Iii());
            sb.append(" HTTP/1.1");
        } else {
            if (!(iilll1 instanceof L11I)) {
                throw new IllegalArgumentException("unknown role");
            }
            sb.append("HTTP/1.1 101 ");
            sb.append(((L11I) iilll1).mo2822IL());
        }
        sb.append("\r\n");
        Iterator<String> itILil = iilll1.ILil();
        while (itILil.hasNext()) {
            String next = itILil.next();
            String strMo2821L11I = iilll1.mo2821L11I(next);
            sb.append(next);
            sb.append(": ");
            sb.append(strMo2821L11I);
            sb.append("\r\n");
        }
        sb.append("\r\n");
        byte[] bArrIL1Iii = p043lLi1LL.I1I.LlLI1.I1I.IL1Iii(sb.toString());
        byte[] content = z ? iilll1.getContent() : null;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((content == null ? 0 : content.length) + bArrIL1Iii.length);
        byteBufferAllocate.put(bArrIL1Iii);
        if (content != null) {
            byteBufferAllocate.put(content);
        }
        byteBufferAllocate.flip();
        return Collections.singletonList(byteBufferAllocate);
    }

    public abstract p043lLi1LL.I1I.p047L11I.ILil ILil(p043lLi1LL.I1I.p049lIiI.IL1Iii iL1Iii) throws iILLL1;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public abstract p043lLi1LL.I1I.p049lIiI.I1I mo2763ILl(p043lLi1LL.I1I.p049lIiI.IL1Iii iL1Iii, InterfaceC0162il interfaceC0162il) throws iILLL1;

    public List<p043lLi1LL.I1I.p046Ll1.iILLL1> Ilil(I1I i1i, ByteBuffer byteBuffer, boolean z) {
        IiL iL1Iii;
        I1I i1i2 = I1I.BINARY;
        if (i1i != i1i2 && i1i != I1I.TEXT) {
            throw new IllegalArgumentException("Only Opcode.BINARY or  Opcode.TEXT are allowed");
        }
        if (this.f4546ILil != null) {
            iL1Iii = new p043lLi1LL.I1I.p046Ll1.I1I();
        } else {
            this.f4546ILil = i1i;
            iL1Iii = i1i == i1i2 ? new p043lLi1LL.I1I.p046Ll1.IL1Iii() : i1i == I1I.TEXT ? new ILL() : null;
        }
        iL1Iii.mo2813il(byteBuffer);
        iL1Iii.m2818L11I(z);
        try {
            iL1Iii.mo2809IiL();
            if (z) {
                this.f4546ILil = null;
            } else {
                this.f4546ILil = i1i;
            }
            return Collections.singletonList(iL1Iii);
        } catch (p043lLi1LL.I1I.p050il.I1I e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public int m2764IL(int i) throws p043lLi1LL.I1I.p050il.I1I {
        if (i >= 0) {
            return i;
        }
        throw new p043lLi1LL.I1I.p050il.I1I(MysqlErrorNumbers.ER_NO, "Negative count");
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public abstract List<p043lLi1LL.I1I.p046Ll1.iILLL1> mo2765IiL(String str, boolean z);

    public abstract void Lil(p043lLi1LL.I1I.IL il, p043lLi1LL.I1I.p046Ll1.iILLL1 iilll1) throws p043lLi1LL.I1I.p050il.I1I;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public abstract p043lLi1LL.I1I.p047L11I.IL1Iii mo2766Ll1();

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public abstract List<p043lLi1LL.I1I.p046Ll1.iILLL1> mo2767L11I(ByteBuffer byteBuffer, boolean z);

    public abstract void iIi1();

    public void iIlLiL(lLi1LL lli1ll) {
        this.f4545IL1Iii = lli1ll;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public abstract ByteBuffer mo2768iILLL1(p043lLi1LL.I1I.p046Ll1.iILLL1 iilll1);

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public abstract p043lLi1LL.I1I.p049lIiI.ILil mo2769lIiI(p043lLi1LL.I1I.p049lIiI.ILil iLil) throws iILLL1;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public int m2770lIlii(p043lLi1LL.I1I.p049lIiI.iILLL1 iilll1) {
        String strMo2821L11I = iilll1.mo2821L11I("Sec-WebSocket-Version");
        if (strMo2821L11I.length() > 0) {
            try {
                return new Integer(strMo2821L11I.trim()).intValue();
            } catch (NumberFormatException unused) {
            }
        }
        return -1;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public abstract IL1Iii mo2771lLi1LL();

    public String toString() {
        return getClass().getSimpleName();
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public List<ByteBuffer> m2772il(p043lLi1LL.I1I.p049lIiI.iILLL1 iilll1) {
        return ILL(iilll1, true);
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public p043lLi1LL.I1I.p049lIiI.iILLL1 m2773lL(ByteBuffer byteBuffer) throws iILLL1 {
        return I11L(byteBuffer, this.f4545IL1Iii);
    }
}
