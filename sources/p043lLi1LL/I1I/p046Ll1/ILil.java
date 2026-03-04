package p043lLi1LL.I1I.p046Ll1;

import com.google.android.flexbox.BuildConfig;
import com.mysql.jdbc.MysqlErrorNumbers;
import java.nio.ByteBuffer;
import p043lLi1LL.I1I.p047L11I.I1I;
import p043lLi1LL.I1I.p050il.lLi1LL;

/* compiled from: CloseFrame.java */
/* loaded from: classes.dex */
public class ILil extends IL {

    /* renamed from: I丨iL, reason: contains not printable characters */
    public int f2102IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public String f2103L11I;

    public ILil() {
        super(I1I.CLOSING);
        m2810lIlii(BuildConfig.FLAVOR);
        m2811llL1ii(1000);
    }

    @Override // p043lLi1LL.I1I.p046Ll1.IL, p043lLi1LL.I1I.p046Ll1.IiL
    /* renamed from: I丨iL */
    public void mo2809IiL() throws p043lLi1LL.I1I.p050il.I1I {
        super.mo2809IiL();
        if (this.f2102IiL == 1007 && this.f2103L11I.isEmpty()) {
            throw new p043lLi1LL.I1I.p050il.I1I(MysqlErrorNumbers.ER_DB_CREATE_EXISTS, "Received text is no valid utf8 string!");
        }
        if (this.f2102IiL == 1005 && this.f2103L11I.length() > 0) {
            throw new p043lLi1LL.I1I.p050il.I1I(MysqlErrorNumbers.ER_NO, "A close frame must have a closecode if it has a reason");
        }
        int i = this.f2102IiL;
        if (i > 1015 && i < 3000) {
            throw new p043lLi1LL.I1I.p050il.I1I(MysqlErrorNumbers.ER_NO, "Trying to send an illegal close code!");
        }
        if (i == 1006 || i == 1015 || i == 1005 || i > 4999 || i < 1000 || i == 1004) {
            throw new lLi1LL("closecode must not be sent over the wire: " + this.f2102IiL);
        }
    }

    public int Lil() {
        return this.f2102IiL;
    }

    public String LlLI1() {
        return this.f2103L11I;
    }

    @Override // p043lLi1LL.I1I.p046Ll1.IiL
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ILil.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        ILil iLil = (ILil) obj;
        if (this.f2102IiL != iLil.f2102IiL) {
            return false;
        }
        String str = this.f2103L11I;
        String str2 = iLil.f2103L11I;
        return str != null ? str.equals(str2) : str2 == null;
    }

    @Override // p043lLi1LL.I1I.p046Ll1.IiL
    public int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + this.f2102IiL) * 31;
        String str = this.f2103L11I;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final void iIi1() {
        byte[] bArrM2801lLi1LL = p043lLi1LL.I1I.LlLI1.I1I.m2801lLi1LL(this.f2103L11I);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(this.f2102IiL);
        byteBufferAllocate.position(2);
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bArrM2801lLi1LL.length + 2);
        byteBufferAllocate2.put(byteBufferAllocate);
        byteBufferAllocate2.put(bArrM2801lLi1LL);
        byteBufferAllocate2.rewind();
        super.mo2813il(byteBufferAllocate2);
    }

    public final void iIlLiL(ByteBuffer byteBuffer, int i) throws p043lLi1LL.I1I.p050il.I1I {
        try {
            try {
                byteBuffer.position(byteBuffer.position() + 2);
                this.f2103L11I = p043lLi1LL.I1I.LlLI1.I1I.Ilil(byteBuffer);
            } catch (IllegalArgumentException unused) {
                throw new p043lLi1LL.I1I.p050il.I1I(MysqlErrorNumbers.ER_DB_CREATE_EXISTS);
            }
        } finally {
            byteBuffer.position(i);
        }
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public void m2810lIlii(String str) {
        if (str == null) {
            str = BuildConfig.FLAVOR;
        }
        this.f2103L11I = str;
        iIi1();
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m2811llL1ii(int i) {
        this.f2102IiL = i;
        if (i == 1015) {
            this.f2102IiL = 1005;
            this.f2103L11I = BuildConfig.FLAVOR;
        }
        iIi1();
    }

    @Override // p043lLi1LL.I1I.p046Ll1.IiL, p043lLi1LL.I1I.p046Ll1.iILLL1
    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public ByteBuffer mo2812lLi1LL() {
        return this.f2102IiL == 1005 ? p043lLi1LL.I1I.LlLI1.ILil.IL1Iii() : super.mo2812lLi1LL();
    }

    @Override // p043lLi1LL.I1I.p046Ll1.IiL
    public String toString() {
        return super.toString() + "code: " + this.f2102IiL;
    }

    @Override // p043lLi1LL.I1I.p046Ll1.IiL
    /* renamed from: 丨il, reason: contains not printable characters */
    public void mo2813il(ByteBuffer byteBuffer) {
        this.f2102IiL = 1005;
        this.f2103L11I = BuildConfig.FLAVOR;
        byteBuffer.mark();
        if (byteBuffer.remaining() == 0) {
            this.f2102IiL = 1000;
            return;
        }
        if (byteBuffer.remaining() == 1) {
            this.f2102IiL = MysqlErrorNumbers.ER_NO;
            return;
        }
        if (byteBuffer.remaining() >= 2) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.position(2);
            byteBufferAllocate.putShort(byteBuffer.getShort());
            byteBufferAllocate.position(0);
            this.f2102IiL = byteBufferAllocate.getInt();
        }
        byteBuffer.reset();
        try {
            iIlLiL(byteBuffer, byteBuffer.position());
        } catch (p043lLi1LL.I1I.p050il.I1I unused) {
            this.f2102IiL = MysqlErrorNumbers.ER_DB_CREATE_EXISTS;
            this.f2103L11I = null;
        }
    }
}
