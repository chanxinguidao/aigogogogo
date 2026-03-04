package Ilil;

import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.BuildConfig;
import com.mysql.jdbc.MysqlDefs;
import com.mysql.jdbc.StatementImpl;
import com.tencent.smtt.sdk.TbsListener;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import okhttp3.internal.http2.Http2Connection;

/* compiled from: Buffer.java */
/* loaded from: classes.dex */
public final class I1I implements lLi1LL, IL, Cloneable, ByteChannel {

    /* renamed from: I丨L, reason: contains not printable characters */
    public static final byte[] f1147IL = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* renamed from: I1I, reason: collision with root package name */
    public long f3664I1I;

    /* renamed from: ILil, reason: collision with root package name */
    @Nullable
    public llL1ii f3665ILil;

    /* compiled from: Buffer.java */
    /* renamed from: Ilil.I1I$I1I, reason: collision with other inner class name */
    public static final class C0072I1I implements Closeable {

        /* renamed from: I1I, reason: collision with root package name */
        public boolean f3666I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public I1I f3667ILil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public llL1ii f1148IL;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public byte[] f1151lLi1LL;

        /* renamed from: Ilil, reason: collision with root package name */
        public long f3668Ilil = -1;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public int f1150iILLL1 = -1;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public int f1149IiL = -1;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public final int m2020IiL() {
            long j = this.f3668Ilil;
            if (j != this.f3667ILil.f3664I1I) {
                return j == -1 ? m2021(0L) : m2021(j + (this.f1149IiL - this.f1150iILLL1));
            }
            throw new IllegalStateException();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f3667ILil == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.f3667ILil = null;
            this.f1148IL = null;
            this.f3668Ilil = -1L;
            this.f1151lLi1LL = null;
            this.f1150iILLL1 = -1;
            this.f1149IiL = -1;
        }

        /* renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final int m2021(long j) {
            if (j >= -1) {
                I1I i1i = this.f3667ILil;
                long j2 = i1i.f3664I1I;
                if (j <= j2) {
                    if (j == -1 || j == j2) {
                        this.f1148IL = null;
                        this.f3668Ilil = j;
                        this.f1151lLi1LL = null;
                        this.f1150iILLL1 = -1;
                        this.f1149IiL = -1;
                        return -1;
                    }
                    long j3 = 0;
                    llL1ii lll1ii = i1i.f3665ILil;
                    llL1ii lll1ii2 = this.f1148IL;
                    if (lll1ii2 != null) {
                        long j4 = this.f3668Ilil - (this.f1150iILLL1 - lll1ii2.f3701ILil);
                        if (j4 > j) {
                            j2 = j4;
                            lll1ii2 = lll1ii;
                            lll1ii = lll1ii2;
                        } else {
                            j3 = j4;
                        }
                    } else {
                        lll1ii2 = lll1ii;
                    }
                    if (j2 - j > j - j3) {
                        while (true) {
                            int i = lll1ii2.f3699I1I;
                            int i2 = lll1ii2.f3701ILil;
                            if (j < (i - i2) + j3) {
                                break;
                            }
                            j3 += i - i2;
                            lll1ii2 = lll1ii2.f1159lLi1LL;
                        }
                    } else {
                        while (j2 > j) {
                            lll1ii = lll1ii.f1158iILLL1;
                            j2 -= lll1ii.f3699I1I - lll1ii.f3701ILil;
                        }
                        lll1ii2 = lll1ii;
                        j3 = j2;
                    }
                    if (this.f3666I1I && lll1ii2.f1157IL) {
                        llL1ii lll1iiM2044lLi1LL = lll1ii2.m2044lLi1LL();
                        I1I i1i2 = this.f3667ILil;
                        if (i1i2.f3665ILil == lll1ii2) {
                            i1i2.f3665ILil = lll1iiM2044lLi1LL;
                        }
                        lll1ii2.I1I(lll1iiM2044lLi1LL);
                        lll1iiM2044lLi1LL.f1158iILLL1.ILil();
                        lll1ii2 = lll1iiM2044lLi1LL;
                    }
                    this.f1148IL = lll1ii2;
                    this.f3668Ilil = j;
                    this.f1151lLi1LL = lll1ii2.f3700IL1Iii;
                    int i3 = lll1ii2.f3701ILil + ((int) (j - j3));
                    this.f1150iILLL1 = i3;
                    int i4 = lll1ii2.f3699I1I;
                    this.f1149IiL = i4;
                    return i4 - i3;
                }
            }
            throw new ArrayIndexOutOfBoundsException(String.format("offset=%s > size=%s", Long.valueOf(j), Long.valueOf(this.f3667ILil.f3664I1I)));
        }
    }

    /* compiled from: Buffer.java */
    public class IL1Iii extends OutputStream {
        public IL1Iii() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return I1I.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i) {
            I1I.this.l1Lll((byte) i);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            I1I.this.lL(bArr, i, i2);
        }
    }

    /* compiled from: Buffer.java */
    public class ILil extends InputStream {
        public ILil() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(I1I.this.f3664I1I, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            I1I i1i = I1I.this;
            if (i1i.f3664I1I > 0) {
                return i1i.mo2005lIlii() & StatementImpl.USES_VARIABLES_UNKNOWN;
            }
            return -1;
        }

        public String toString() {
            return I1I.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            return I1I.this.m2009li11(bArr, i, i2);
        }
    }

    public llL1ii I1(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException();
        }
        llL1ii lll1ii = this.f3665ILil;
        if (lll1ii == null) {
            llL1ii lll1iiILil = lIlii.ILil();
            this.f3665ILil = lll1iiILil;
            lll1iiILil.f1158iILLL1 = lll1iiILil;
            lll1iiILil.f1159lLi1LL = lll1iiILil;
            return lll1iiILil;
        }
        llL1ii lll1ii2 = lll1ii.f1158iILLL1;
        if (lll1ii2.f3699I1I + i <= 8192 && lll1ii2.f3702Ilil) {
            return lll1ii2;
        }
        llL1ii lll1iiILil2 = lIlii.ILil();
        lll1ii2.I1I(lll1iiILil2);
        return lll1iiILil2;
    }

    @Override // Ilil.lLi1LL
    public void I11L(long j) throws EOFException {
        while (j > 0) {
            if (this.f3665ILil == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, r0.f3699I1I - r0.f3701ILil);
            long j2 = iMin;
            this.f3664I1I -= j2;
            j -= j2;
            llL1ii lll1ii = this.f3665ILil;
            int i = lll1ii.f3701ILil + iMin;
            lll1ii.f3701ILil = i;
            if (i == lll1ii.f3699I1I) {
                this.f3665ILil = lll1ii.ILil();
                lIlii.IL1Iii(lll1ii);
            }
        }
    }

    @Override // Ilil.IL
    public long I11li1(I11li1 i11li1) throws IOException {
        if (i11li1 == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long j2 = i11li1.read(this, 8192L);
            if (j2 == -1) {
                return j;
            }
            j += j2;
        }
    }

    @Override // Ilil.IL
    public IL I1I() {
        return this;
    }

    public I1I I1IILIIL(long j) {
        if (j == 0) {
            l1Lll(48);
            return this;
        }
        boolean z = false;
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                Liil1L1l("-9223372036854775808");
                return this;
            }
            z = true;
        }
        if (j >= 100000000) {
            i = j < 1000000000000L ? j < 10000000000L ? j < Http2Connection.DEGRADED_PONG_TIMEOUT_NS ? 9 : 10 : j < 100000000000L ? 11 : 12 : j < 1000000000000000L ? j < 10000000000000L ? 13 : j < 100000000000000L ? 14 : 15 : j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
        } else if (j >= 10000) {
            i = j < 1000000 ? j < 100000 ? 5 : 6 : j < 10000000 ? 7 : 8;
        } else if (j >= 100) {
            i = j < 1000 ? 3 : 4;
        } else if (j >= 10) {
            i = 2;
        }
        if (z) {
            i++;
        }
        llL1ii lll1iiI1 = I1(i);
        byte[] bArr = lll1iiI1.f3700IL1Iii;
        int i2 = lll1iiI1.f3699I1I + i;
        while (j != 0) {
            i2--;
            bArr[i2] = f1147IL[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        lll1iiI1.f3699I1I += i;
        this.f3664I1I += i;
        return this;
    }

    /* renamed from: I1L丨11L, reason: contains not printable characters */
    public long m1976I1L11L(iILLL1 iilll1) {
        return m1978ILLIi(iilll1, 0L);
    }

    /* renamed from: IIi丨丨I, reason: contains not printable characters */
    public final I1I m1977IIiI(I1I i1i, long j, long j2) {
        if (i1i == null) {
            throw new IllegalArgumentException("out == null");
        }
        I11L.ILil(this.f3664I1I, j, j2);
        if (j2 == 0) {
            return this;
        }
        i1i.f3664I1I += j2;
        llL1ii lll1ii = this.f3665ILil;
        while (true) {
            int i = lll1ii.f3699I1I;
            int i2 = lll1ii.f3701ILil;
            if (j < i - i2) {
                break;
            }
            j -= i - i2;
            lll1ii = lll1ii.f1159lLi1LL;
        }
        while (j2 > 0) {
            llL1ii lll1iiM2042IL = lll1ii.m2042IL();
            int i3 = (int) (lll1iiM2042IL.f3701ILil + j);
            lll1iiM2042IL.f3701ILil = i3;
            lll1iiM2042IL.f3699I1I = Math.min(i3 + ((int) j2), lll1iiM2042IL.f3699I1I);
            llL1ii lll1ii2 = i1i.f3665ILil;
            if (lll1ii2 == null) {
                lll1iiM2042IL.f1158iILLL1 = lll1iiM2042IL;
                lll1iiM2042IL.f1159lLi1LL = lll1iiM2042IL;
                i1i.f3665ILil = lll1iiM2042IL;
            } else {
                lll1ii2.f1158iILLL1.I1I(lll1iiM2042IL);
            }
            j2 -= lll1iiM2042IL.f3699I1I - lll1iiM2042IL.f3701ILil;
            lll1ii = lll1ii.f1159lLi1LL;
            j = 0;
        }
        return this;
    }

    @Override // Ilil.lLi1LL, Ilil.IL
    public I1I IL1Iii() {
        return this;
    }

    @Override // Ilil.lLi1LL
    public boolean ILL() {
        return this.f3664I1I == 0;
    }

    /* renamed from: ILL丨Ii, reason: contains not printable characters */
    public long m1978ILLIi(iILLL1 iilll1, long j) {
        int i;
        int i2;
        long j2 = 0;
        if (j < 0) {
            throw new IllegalArgumentException("fromIndex < 0");
        }
        llL1ii lll1ii = this.f3665ILil;
        if (lll1ii == null) {
            return -1L;
        }
        long j3 = this.f3664I1I;
        if (j3 - j < j) {
            while (j3 > j) {
                lll1ii = lll1ii.f1158iILLL1;
                j3 -= lll1ii.f3699I1I - lll1ii.f3701ILil;
            }
        } else {
            while (true) {
                long j4 = (lll1ii.f3699I1I - lll1ii.f3701ILil) + j2;
                if (j4 >= j) {
                    break;
                }
                lll1ii = lll1ii.f1159lLi1LL;
                j2 = j4;
            }
            j3 = j2;
        }
        if (iilll1.size() == 2) {
            byte b = iilll1.getByte(0);
            byte b2 = iilll1.getByte(1);
            while (j3 < this.f3664I1I) {
                byte[] bArr = lll1ii.f3700IL1Iii;
                i = (int) ((lll1ii.f3701ILil + j) - j3);
                int i3 = lll1ii.f3699I1I;
                while (i < i3) {
                    byte b3 = bArr[i];
                    if (b3 == b || b3 == b2) {
                        i2 = lll1ii.f3701ILil;
                        return (i - i2) + j3;
                    }
                    i++;
                }
                j3 += lll1ii.f3699I1I - lll1ii.f3701ILil;
                lll1ii = lll1ii.f1159lLi1LL;
                j = j3;
            }
            return -1L;
        }
        byte[] bArrInternalArray = iilll1.internalArray();
        while (j3 < this.f3664I1I) {
            byte[] bArr2 = lll1ii.f3700IL1Iii;
            i = (int) ((lll1ii.f3701ILil + j) - j3);
            int i4 = lll1ii.f3699I1I;
            while (i < i4) {
                byte b4 = bArr2[i];
                for (byte b5 : bArrInternalArray) {
                    if (b4 == b5) {
                        i2 = lll1ii.f3701ILil;
                        return (i - i2) + j3;
                    }
                }
                i++;
            }
            j3 += lll1ii.f3699I1I - lll1ii.f3701ILil;
            lll1ii = lll1ii.f1159lLi1LL;
            j = j3;
        }
        return -1L;
    }

    @Override // Ilil.lLi1LL
    public iILLL1 ILil(long j) throws EOFException {
        return new iILLL1(mo20181(j));
    }

    @Override // Ilil.IL
    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public /* bridge */ /* synthetic */ IL mo1979ILl() throws IOException {
        m2008lliiI1();
        return this;
    }

    @Override // Ilil.lLi1LL
    public int Ilil() {
        long j = this.f3664I1I;
        if (j < 4) {
            throw new IllegalStateException("size < 4: " + this.f3664I1I);
        }
        llL1ii lll1ii = this.f3665ILil;
        int i = lll1ii.f3701ILil;
        int i2 = lll1ii.f3699I1I;
        if (i2 - i < 4) {
            return ((mo2005lIlii() & StatementImpl.USES_VARIABLES_UNKNOWN) << 24) | ((mo2005lIlii() & StatementImpl.USES_VARIABLES_UNKNOWN) << 16) | ((mo2005lIlii() & StatementImpl.USES_VARIABLES_UNKNOWN) << 8) | (mo2005lIlii() & StatementImpl.USES_VARIABLES_UNKNOWN);
        }
        byte[] bArr = lll1ii.f3700IL1Iii;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & StatementImpl.USES_VARIABLES_UNKNOWN) << 24) | ((bArr[i3] & StatementImpl.USES_VARIABLES_UNKNOWN) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & StatementImpl.USES_VARIABLES_UNKNOWN) << 8);
        int i8 = i6 + 1;
        int i9 = i7 | (bArr[i6] & StatementImpl.USES_VARIABLES_UNKNOWN);
        this.f3664I1I = j - 4;
        if (i8 == i2) {
            this.f3665ILil = lll1ii.ILil();
            lIlii.IL1Iii(lll1ii);
        } else {
            lll1ii.f3701ILil = i8;
        }
        return i9;
    }

    /* renamed from: I丨, reason: contains not printable characters */
    public final long m1980I() {
        return this.f3664I1I;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a3 A[EDGE_INSN: B:44:0x00a3->B:38:0x00a3 BREAK  A[LOOP:0: B:5:0x000b->B:46:?], SYNTHETIC] */
    @Override // Ilil.lLi1LL
    /* renamed from: I丨Ii, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo1981IIi() {
        /*
            r15 = this;
            long r0 = r15.f3664I1I
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto Laa
            r0 = 0
            r4 = r2
            r1 = 0
        Lb:
            Ilil.ll丨L1ii r6 = r15.f3665ILil
            byte[] r7 = r6.f3700IL1Iii
            int r8 = r6.f3701ILil
            int r9 = r6.f3699I1I
        L13:
            if (r8 >= r9) goto L8f
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L22
            r11 = 57
            if (r10 > r11) goto L22
            int r11 = r10 + (-48)
            goto L3a
        L22:
            r11 = 97
            if (r10 < r11) goto L2f
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L2f
            int r11 = r10 + (-97)
        L2c:
            int r11 = r11 + 10
            goto L3a
        L2f:
            r11 = 65
            if (r10 < r11) goto L70
            r11 = 70
            if (r10 > r11) goto L70
            int r11 = r10 + (-65)
            goto L2c
        L3a:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 != 0) goto L4a
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L13
        L4a:
            Ilil.I1I r0 = new Ilil.I1I
            r0.<init>()
            r0.ill1LI1l(r4)
            r0.l1Lll(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.mo1992LlLLL()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L70:
            if (r0 == 0) goto L74
            r1 = 1
            goto L8f
        L74:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.append(r2)
            java.lang.String r2 = java.lang.Integer.toHexString(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L8f:
            if (r8 != r9) goto L9b
            Ilil.ll丨L1ii r7 = r6.ILil()
            r15.f3665ILil = r7
            Ilil.lIlii.IL1Iii(r6)
            goto L9d
        L9b:
            r6.f3701ILil = r8
        L9d:
            if (r1 != 0) goto La3
            Ilil.ll丨L1ii r6 = r15.f3665ILil
            if (r6 != 0) goto Lb
        La3:
            long r1 = r15.f3664I1I
            long r6 = (long) r0
            long r1 = r1 - r6
            r15.f3664I1I = r1
            return r4
        Laa:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Ilil.I1I.mo1981IIi():long");
    }

    @Override // Ilil.IL
    /* renamed from: I丨L, reason: contains not printable characters */
    public /* bridge */ /* synthetic */ IL mo1982IL(int i) throws IOException {
        m1994iIl1il(i);
        return this;
    }

    /* renamed from: L11丨, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public I1I clone() {
        I1I i1i = new I1I();
        if (this.f3664I1I == 0) {
            return i1i;
        }
        llL1ii lll1iiM2042IL = this.f3665ILil.m2042IL();
        i1i.f3665ILil = lll1iiM2042IL;
        lll1iiM2042IL.f1158iILLL1 = lll1iiM2042IL;
        lll1iiM2042IL.f1159lLi1LL = lll1iiM2042IL;
        llL1ii lll1ii = this.f3665ILil;
        while (true) {
            lll1ii = lll1ii.f1159lLi1LL;
            if (lll1ii == this.f3665ILil) {
                i1i.f3664I1I = this.f3664I1I;
                return i1i;
            }
            i1i.f3665ILil.f1158iILLL1.I1I(lll1ii.m2042IL());
        }
    }

    @Override // Ilil.lLi1LL
    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public short mo1984L111() {
        return I11L.m1974IL(mo2016());
    }

    public I1I L1iI1(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        lL(bArr, 0, bArr.length);
        return this;
    }

    public I1I LI11(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + i);
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (charset.equals(I11L.f3663IL1Iii)) {
            LL(str, i, i2);
            return this;
        }
        byte[] bytes = str.substring(i, i2).getBytes(charset);
        lL(bytes, 0, bytes.length);
        return this;
    }

    /* renamed from: LI丨l, reason: contains not printable characters */
    public String m1985LIl(long j) throws EOFException {
        return m1998ili11(j, I11L.f3663IL1Iii);
    }

    @Override // Ilil.lLi1LL
    /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public InputStream mo1986LIll() {
        return new ILil();
    }

    public I1I LL(String str, int i, int i2) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: " + i);
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                llL1ii lll1iiI1 = I1(1);
                byte[] bArr = lll1iiI1.f3700IL1Iii;
                int i3 = lll1iiI1.f3699I1I - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt;
                while (i4 < iMin) {
                    char cCharAt2 = str.charAt(i4);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i4 + i3] = (byte) cCharAt2;
                    i4++;
                }
                int i5 = lll1iiI1.f3699I1I;
                int i6 = (i3 + i4) - i5;
                lll1iiI1.f3699I1I = i5 + i6;
                this.f3664I1I += i6;
                i = i4;
            } else {
                if (cCharAt < 2048) {
                    l1Lll((cCharAt >> 6) | 192);
                    l1Lll((cCharAt & '?') | 128);
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    l1Lll((cCharAt >> '\f') | TbsListener.ErrorCode.EXCEED_INCR_UPDATE);
                    l1Lll(((cCharAt >> 6) & 63) | 128);
                    l1Lll((cCharAt & '?') | 128);
                } else {
                    int i7 = i + 1;
                    char cCharAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                    if (cCharAt > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        l1Lll(63);
                        i = i7;
                    } else {
                        int i8 = (((cCharAt & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        l1Lll((i8 >> 18) | TbsListener.ErrorCode.TPATCH_VERSION_FAILED);
                        l1Lll(((i8 >> 12) & 63) | 128);
                        l1Lll(((i8 >> 6) & 63) | 128);
                        l1Lll((i8 & 63) | 128);
                        i += 2;
                    }
                }
                i++;
            }
        }
        return this;
    }

    @Override // Ilil.IL
    public /* bridge */ /* synthetic */ IL LL1IL(iILLL1 iilll1) throws IOException {
        m2010i11i(iilll1);
        return this;
    }

    public final byte LLL(long j) {
        int i;
        I11L.ILil(this.f3664I1I, j, 1L);
        long j2 = this.f3664I1I;
        if (j2 - j <= j) {
            long j3 = j - j2;
            llL1ii lll1ii = this.f3665ILil;
            do {
                lll1ii = lll1ii.f1158iILLL1;
                int i2 = lll1ii.f3699I1I;
                i = lll1ii.f3701ILil;
                j3 += i2 - i;
            } while (j3 < 0);
            return lll1ii.f3700IL1Iii[i + ((int) j3)];
        }
        llL1ii lll1ii2 = this.f3665ILil;
        while (true) {
            int i3 = lll1ii2.f3699I1I;
            int i4 = lll1ii2.f3701ILil;
            long j4 = i3 - i4;
            if (j < j4) {
                return lll1ii2.f3700IL1Iii[i4 + ((int) j)];
            }
            j -= j4;
            lll1ii2 = lll1ii2.f1159lLi1LL;
        }
    }

    public I1I LiL1(String str, Charset charset) {
        LI11(str, 0, str.length(), charset);
        return this;
    }

    public I1I Liil1L1l(String str) {
        LL(str, 0, str.length());
        return this;
    }

    @Override // Ilil.lLi1LL
    public String Lil(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: " + j);
        }
        long j2 = RecyclerView.FOREVER_NS;
        if (j != RecyclerView.FOREVER_NS) {
            j2 = j + 1;
        }
        long jM1993iI1iI = m1993iI1iI((byte) 10, 0L, j2);
        if (jM1993iI1iI != -1) {
            return iI(jM1993iI1iI);
        }
        if (j2 < m1980I() && LLL(j2 - 1) == 13 && LLL(j2) == 10) {
            return iI(j2);
        }
        I1I i1i = new I1I();
        m1977IIiI(i1i, 0L, Math.min(32L, m1980I()));
        throw new EOFException("\\n not found: limit=" + Math.min(m1980I(), j) + " content=" + i1i.i1().hex() + (char) 8230);
    }

    /* renamed from: LlIl丨, reason: contains not printable characters */
    public final long m1987LlIl() {
        long j = this.f3664I1I;
        if (j == 0) {
            return 0L;
        }
        llL1ii lll1ii = this.f3665ILil.f1158iILLL1;
        return (lll1ii.f3699I1I >= 8192 || !lll1ii.f3702Ilil) ? j : j - (r3 - lll1ii.f3701ILil);
    }

    @Override // Ilil.IL
    public /* bridge */ /* synthetic */ IL LlLI1(String str) throws IOException {
        Liil1L1l(str);
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
    
        if (r19 == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0057, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0058, code lost:
    
        return r11;
     */
    /* renamed from: LlLiL丨L丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m1988LlLiLL(Ilil.C0140ILl r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 161
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Ilil.I1I.m1988LlLiLL(Ilil.IL丨丨l, boolean):int");
    }

    @Override // Ilil.IL
    /* renamed from: Ll丨1, reason: contains not printable characters */
    public /* bridge */ /* synthetic */ IL mo1989Ll1(int i) throws IOException {
        l1Lll(i);
        return this;
    }

    @Override // Ilil.IL
    /* renamed from: L丨1l, reason: contains not printable characters */
    public OutputStream mo1990L1l() {
        return new IL1Iii();
    }

    @Override // Ilil.lLi1LL
    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public byte[] mo1991L11I() {
        try {
            return mo20181(this.f3664I1I);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // Ilil.lLi1LL
    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public String mo1992LlLLL() {
        try {
            return m1998ili11(this.f3664I1I, I11L.f3663IL1Iii);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // Ilil.I11li1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I1I)) {
            return false;
        }
        I1I i1i = (I1I) obj;
        long j = this.f3664I1I;
        if (j != i1i.f3664I1I) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        llL1ii lll1ii = this.f3665ILil;
        llL1ii lll1ii2 = i1i.f3665ILil;
        int i = lll1ii.f3701ILil;
        int i2 = lll1ii2.f3701ILil;
        while (j2 < this.f3664I1I) {
            long jMin = Math.min(lll1ii.f3699I1I - i, lll1ii2.f3699I1I - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (lll1ii.f3700IL1Iii[i] != lll1ii2.f3700IL1Iii[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == lll1ii.f3699I1I) {
                lll1ii = lll1ii.f1159lLi1LL;
                i = lll1ii.f3701ILil;
            }
            if (i2 == lll1ii2.f3699I1I) {
                lll1ii2 = lll1ii2.f1159lLi1LL;
                i2 = lll1ii2.f3701ILil;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // Ilil.IL, Ilil.iIlLiL, java.io.Flushable
    public void flush() {
    }

    public int hashCode() {
        llL1ii lll1ii = this.f3665ILil;
        if (lll1ii == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = lll1ii.f3699I1I;
            for (int i3 = lll1ii.f3701ILil; i3 < i2; i3++) {
                i = (i * 31) + lll1ii.f3700IL1Iii[i3];
            }
            lll1ii = lll1ii.f1159lLi1LL;
        } while (lll1ii != this.f3665ILil);
        return i;
    }

    public iILLL1 i1() {
        return new iILLL1(mo1991L11I());
    }

    public String iI(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (LLL(j2) == 13) {
                String strM1985LIl = m1985LIl(j2);
                I11L(2L);
                return strM1985LIl;
            }
        }
        String strM1985LIl2 = m1985LIl(j);
        I11L(1L);
        return strM1985LIl2;
    }

    /* renamed from: iI1i丨I, reason: contains not printable characters */
    public long m1993iI1iI(byte b, long j, long j2) {
        llL1ii lll1ii;
        long j3 = 0;
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.f3664I1I), Long.valueOf(j), Long.valueOf(j2)));
        }
        long j4 = this.f3664I1I;
        long j5 = j2 > j4 ? j4 : j2;
        if (j == j5 || (lll1ii = this.f3665ILil) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                lll1ii = lll1ii.f1158iILLL1;
                j4 -= lll1ii.f3699I1I - lll1ii.f3701ILil;
            }
        } else {
            while (true) {
                long j6 = (lll1ii.f3699I1I - lll1ii.f3701ILil) + j3;
                if (j6 >= j) {
                    break;
                }
                lll1ii = lll1ii.f1159lLi1LL;
                j3 = j6;
            }
            j4 = j3;
        }
        long j7 = j;
        while (j4 < j5) {
            byte[] bArr = lll1ii.f3700IL1Iii;
            int iMin = (int) Math.min(lll1ii.f3699I1I, (lll1ii.f3701ILil + j5) - j4);
            for (int i = (int) ((lll1ii.f3701ILil + j7) - j4); i < iMin; i++) {
                if (bArr[i] == b) {
                    return (i - lll1ii.f3701ILil) + j4;
                }
            }
            j4 += lll1ii.f3699I1I - lll1ii.f3701ILil;
            lll1ii = lll1ii.f1159lLi1LL;
            j7 = j4;
        }
        return -1L;
    }

    @Override // Ilil.IL
    public /* bridge */ /* synthetic */ IL iIi1(byte[] bArr, int i, int i2) throws IOException {
        lL(bArr, i, i2);
        return this;
    }

    public final C0072I1I iIilII1(C0072I1I c0072i1i) {
        if (c0072i1i.f3667ILil != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        c0072i1i.f3667ILil = this;
        c0072i1i.f3666I1I = true;
        return c0072i1i;
    }

    /* renamed from: iIl1il丨, reason: contains not printable characters */
    public I1I m1994iIl1il(int i) {
        llL1ii lll1iiI1 = I1(2);
        byte[] bArr = lll1iiI1.f3700IL1Iii;
        int i2 = lll1iiI1.f3699I1I;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        lll1iiI1.f3699I1I = i3 + 1;
        this.f3664I1I += 2;
        return this;
    }

    @Override // Ilil.lLi1LL
    public void iIlLiL(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int iM2009li11 = m2009li11(bArr, i, bArr.length - i);
            if (iM2009li11 == -1) {
                throw new EOFException();
            }
            i += iM2009li11;
        }
    }

    @Override // Ilil.lLi1LL
    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public long mo1995iILLL1() {
        long j = this.f3664I1I;
        if (j < 8) {
            throw new IllegalStateException("size < 8: " + this.f3664I1I);
        }
        llL1ii lll1ii = this.f3665ILil;
        int i = lll1ii.f3701ILil;
        int i2 = lll1ii.f3699I1I;
        if (i2 - i < 8) {
            return ((Ilil() & MysqlDefs.LENGTH_LONGBLOB) << 32) | (MysqlDefs.LENGTH_LONGBLOB & Ilil());
        }
        byte[] bArr = lll1ii.f3700IL1Iii;
        long j2 = (bArr[i] & 255) << 56;
        long j3 = ((bArr[r11] & 255) << 48) | j2;
        long j4 = j3 | ((bArr[r6] & 255) << 40);
        long j5 = j4 | ((bArr[r11] & 255) << 32) | ((bArr[r6] & 255) << 24);
        long j6 = j5 | ((bArr[r9] & 255) << 16);
        long j7 = j6 | ((bArr[r6] & 255) << 8);
        int i3 = i + 1 + 1 + 1 + 1 + 1 + 1 + 1 + 1;
        long j8 = j7 | (bArr[r9] & 255);
        this.f3664I1I = j - 8;
        if (i3 == i2) {
            this.f3665ILil = lll1ii.ILil();
            lIlii.IL1Iii(lll1ii);
        } else {
            lll1ii.f3701ILil = i3;
        }
        return j8;
    }

    /* renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final iILLL1 m1996iILilI(int i) {
        return i == 0 ? iILLL1.EMPTY : new iIi1(this, i);
    }

    /* renamed from: iiIIi丨11, reason: contains not printable characters */
    public final iILLL1 m1997iiIIi11() {
        long j = this.f3664I1I;
        if (j <= 2147483647L) {
            return m1996iILilI((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f3664I1I);
    }

    /* renamed from: ili丨11, reason: contains not printable characters */
    public String m1998ili11(long j, Charset charset) throws EOFException {
        I11L.ILil(this.f3664I1I, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        if (j == 0) {
            return BuildConfig.FLAVOR;
        }
        llL1ii lll1ii = this.f3665ILil;
        if (lll1ii.f3701ILil + j > lll1ii.f3699I1I) {
            return new String(mo20181(j), charset);
        }
        String str = new String(lll1ii.f3700IL1Iii, lll1ii.f3701ILil, (int) j, charset);
        int i = (int) (lll1ii.f3701ILil + j);
        lll1ii.f3701ILil = i;
        this.f3664I1I -= j;
        if (i == lll1ii.f3699I1I) {
            this.f3665ILil = lll1ii.ILil();
            lIlii.IL1Iii(lll1ii);
        }
        return str;
    }

    public I1I ill1LI1l(long j) {
        if (j == 0) {
            l1Lll(48);
            return this;
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        llL1ii lll1iiI1 = I1(iNumberOfTrailingZeros);
        byte[] bArr = lll1iiI1.f3700IL1Iii;
        int i = lll1iiI1.f3699I1I;
        for (int i2 = (i + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = f1147IL[(int) (15 & j)];
            j >>>= 4;
        }
        lll1iiI1.f3699I1I += iNumberOfTrailingZeros;
        this.f3664I1I += iNumberOfTrailingZeros;
        return this;
    }

    @Override // Ilil.lLi1LL
    /* renamed from: il丨l丨, reason: contains not printable characters */
    public int mo1999ill(C0140ILl c0140ILl) {
        int iM1988LlLiLL = m1988LlLiLL(c0140ILl, false);
        if (iM1988LlLiLL == -1) {
            return -1;
        }
        try {
            I11L(c0140ILl.f3681ILil[iM1988LlLiLL].size());
            return iM1988LlLiLL;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    /* renamed from: i丨1I1I1l, reason: contains not printable characters */
    public I1I m2000i1I1I1l(int i) {
        if (i < 128) {
            l1Lll(i);
        } else if (i < 2048) {
            l1Lll((i >> 6) | 192);
            l1Lll((i & 63) | 128);
        } else if (i < 65536) {
            if (i < 55296 || i > 57343) {
                l1Lll((i >> 12) | TbsListener.ErrorCode.EXCEED_INCR_UPDATE);
                l1Lll(((i >> 6) & 63) | 128);
                l1Lll((i & 63) | 128);
            } else {
                l1Lll(63);
            }
        } else {
            if (i > 1114111) {
                throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
            }
            l1Lll((i >> 18) | TbsListener.ErrorCode.TPATCH_VERSION_FAILED);
            l1Lll(((i >> 12) & 63) | 128);
            l1Lll(((i >> 6) & 63) | 128);
            l1Lll((i & 63) | 128);
        }
        return this;
    }

    @Override // Ilil.IL
    /* renamed from: l1IIi1丨, reason: contains not printable characters */
    public /* bridge */ /* synthetic */ IL mo2001l1IIi1(long j) throws IOException {
        I1IILIIL(j);
        return this;
    }

    public I1I l1Lll(int i) {
        llL1ii lll1iiI1 = I1(1);
        byte[] bArr = lll1iiI1.f3700IL1Iii;
        int i2 = lll1iiI1.f3699I1I;
        lll1iiI1.f3699I1I = i2 + 1;
        bArr[i2] = (byte) i;
        this.f3664I1I++;
        return this;
    }

    /* renamed from: lIIiIlL丨, reason: contains not printable characters */
    public I1I m2002lIIiIlL(int i) {
        llL1ii lll1iiI1 = I1(4);
        byte[] bArr = lll1iiI1.f3700IL1Iii;
        int i2 = lll1iiI1.f3699I1I;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        lll1iiI1.f3699I1I = i5 + 1;
        this.f3664I1I += 4;
        return this;
    }

    @Override // Ilil.lLi1LL
    /* renamed from: lIi丨I, reason: contains not printable characters */
    public void mo2003lIiI(I1I i1i, long j) throws EOFException {
        long j2 = this.f3664I1I;
        if (j2 >= j) {
            i1i.write(this, j);
        } else {
            i1i.write(this, j2);
            throw new EOFException();
        }
    }

    @Override // Ilil.IL
    /* renamed from: lI丨II, reason: contains not printable characters */
    public /* bridge */ /* synthetic */ IL mo2004lIII(byte[] bArr) throws IOException {
        L1iI1(bArr);
        return this;
    }

    @Override // Ilil.lLi1LL
    /* renamed from: lI丨lii, reason: contains not printable characters */
    public byte mo2005lIlii() {
        long j = this.f3664I1I;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        llL1ii lll1ii = this.f3665ILil;
        int i = lll1ii.f3701ILil;
        int i2 = lll1ii.f3699I1I;
        int i3 = i + 1;
        byte b = lll1ii.f3700IL1Iii[i];
        this.f3664I1I = j - 1;
        if (i3 == i2) {
            this.f3665ILil = lll1ii.ILil();
            lIlii.IL1Iii(lll1ii);
        } else {
            lll1ii.f3701ILil = i3;
        }
        return b;
    }

    public I1I lL(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = i2;
        I11L.ILil(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            llL1ii lll1iiI1 = I1(1);
            int iMin = Math.min(i3 - i, 8192 - lll1iiI1.f3699I1I);
            System.arraycopy(bArr, i, lll1iiI1.f3700IL1Iii, lll1iiI1.f3699I1I, iMin);
            i += iMin;
            lll1iiI1.f3699I1I += iMin;
        }
        this.f3664I1I += j;
        return this;
    }

    @Override // Ilil.lLi1LL
    public void llI(long j) throws EOFException {
        if (this.f3664I1I < j) {
            throw new EOFException();
        }
    }

    @Override // Ilil.lLi1LL
    public String llliI() throws EOFException {
        return Lil(RecyclerView.FOREVER_NS);
    }

    @Override // Ilil.lLi1LL
    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public String mo2006llL1ii(Charset charset) {
        try {
            return m1998ili11(this.f3664I1I, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // Ilil.IL
    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public /* bridge */ /* synthetic */ IL mo2007lLi1LL(int i) throws IOException {
        m2002lIIiIlL(i);
        return this;
    }

    /* renamed from: l丨liiI1, reason: contains not printable characters */
    public I1I m2008lliiI1() {
        return this;
    }

    /* renamed from: l丨丨i11, reason: contains not printable characters */
    public int m2009li11(byte[] bArr, int i, int i2) {
        I11L.ILil(bArr.length, i, i2);
        llL1ii lll1ii = this.f3665ILil;
        if (lll1ii == null) {
            return -1;
        }
        int iMin = Math.min(i2, lll1ii.f3699I1I - lll1ii.f3701ILil);
        System.arraycopy(lll1ii.f3700IL1Iii, lll1ii.f3701ILil, bArr, i, iMin);
        int i3 = lll1ii.f3701ILil + iMin;
        lll1ii.f3701ILil = i3;
        this.f3664I1I -= iMin;
        if (i3 == lll1ii.f3699I1I) {
            this.f3665ILil = lll1ii.ILil();
            lIlii.IL1Iii(lll1ii);
        }
        return iMin;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        llL1ii lll1ii = this.f3665ILil;
        if (lll1ii == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), lll1ii.f3699I1I - lll1ii.f3701ILil);
        byteBuffer.put(lll1ii.f3700IL1Iii, lll1ii.f3701ILil, iMin);
        int i = lll1ii.f3701ILil + iMin;
        lll1ii.f3701ILil = i;
        this.f3664I1I -= iMin;
        if (i == lll1ii.f3699I1I) {
            this.f3665ILil = lll1ii.ILil();
            lIlii.IL1Iii(lll1ii);
        }
        return iMin;
    }

    @Override // Ilil.I11li1, Ilil.iIlLiL
    public lL timeout() {
        return lL.NONE;
    }

    public String toString() {
        return m1997iiIIi11().toString();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            llL1ii lll1iiI1 = I1(1);
            int iMin = Math.min(i, 8192 - lll1iiI1.f3699I1I);
            byteBuffer.get(lll1iiI1.f3700IL1Iii, lll1iiI1.f3699I1I, iMin);
            i -= iMin;
            lll1iiI1.f3699I1I += iMin;
        }
        this.f3664I1I += iRemaining;
        return iRemaining;
    }

    /* renamed from: 丨i1丨1i, reason: contains not printable characters */
    public I1I m2010i11i(iILLL1 iilll1) {
        if (iilll1 == null) {
            throw new IllegalArgumentException("byteString == null");
        }
        iilll1.write(this);
        return this;
    }

    /* renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public I1I m2011i11LL(long j) {
        llL1ii lll1iiI1 = I1(8);
        byte[] bArr = lll1iiI1.f3700IL1Iii;
        int i = lll1iiI1.f3699I1I;
        int i2 = i + 1;
        bArr[i] = (byte) ((j >>> 56) & 255);
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((j >>> 48) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((j >>> 40) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((j >>> 32) & 255);
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((j >>> 24) & 255);
        int i7 = i6 + 1;
        bArr[i6] = (byte) ((j >>> 16) & 255);
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((j >>> 8) & 255);
        bArr[i8] = (byte) (j & 255);
        lll1iiI1.f3699I1I = i8 + 1;
        this.f3664I1I += 8;
        return this;
    }

    @Override // Ilil.lLi1LL
    /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public long mo2012iILLl(byte b) {
        return m1993iI1iI(b, 0L, RecyclerView.FOREVER_NS);
    }

    @Override // Ilil.lLi1LL
    /* renamed from: 丨il, reason: contains not printable characters */
    public I1I mo2013il() {
        return this;
    }

    @Override // Ilil.IL
    /* renamed from: 丨lL, reason: contains not printable characters */
    public /* bridge */ /* synthetic */ IL mo2014lL(long j) throws IOException {
        ill1LI1l(j);
        return this;
    }

    @Override // Ilil.lLi1LL
    /* renamed from: 丨l丨, reason: contains not printable characters */
    public int mo2015l() {
        return I11L.I1I(Ilil());
    }

    @Override // Ilil.lLi1LL
    /* renamed from: 丨丨, reason: contains not printable characters */
    public short mo2016() {
        long j = this.f3664I1I;
        if (j < 2) {
            throw new IllegalStateException("size < 2: " + this.f3664I1I);
        }
        llL1ii lll1ii = this.f3665ILil;
        int i = lll1ii.f3701ILil;
        int i2 = lll1ii.f3699I1I;
        if (i2 - i < 2) {
            return (short) (((mo2005lIlii() & StatementImpl.USES_VARIABLES_UNKNOWN) << 8) | (mo2005lIlii() & StatementImpl.USES_VARIABLES_UNKNOWN));
        }
        byte[] bArr = lll1ii.f3700IL1Iii;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & StatementImpl.USES_VARIABLES_UNKNOWN) << 8) | (bArr[i3] & StatementImpl.USES_VARIABLES_UNKNOWN);
        this.f3664I1I = j - 2;
        if (i4 == i2) {
            this.f3665ILil = lll1ii.ILil();
            lIlii.IL1Iii(lll1ii);
        } else {
            lll1ii.f3701ILil = i4;
        }
        return (short) i5;
    }

    @Override // Ilil.lLi1LL
    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public long mo2017LLlI1(iIlLiL iillil) throws IOException {
        long j = this.f3664I1I;
        if (j > 0) {
            iillil.write(this, j);
        }
        return j;
    }

    @Override // Ilil.lLi1LL
    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public byte[] mo20181(long j) throws EOFException {
        I11L.ILil(this.f3664I1I, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            iIlLiL(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
    }

    /* renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final void m2019() {
        try {
            I11L(this.f3664I1I);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // Ilil.iIlLiL
    public void write(I1I i1i, long j) {
        if (i1i == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (i1i != this) {
            I11L.ILil(i1i.f3664I1I, 0L, j);
            while (j > 0) {
                llL1ii lll1ii = i1i.f3665ILil;
                if (j < lll1ii.f3699I1I - lll1ii.f3701ILil) {
                    llL1ii lll1ii2 = this.f3665ILil;
                    llL1ii lll1ii3 = lll1ii2 != null ? lll1ii2.f1158iILLL1 : null;
                    if (lll1ii3 != null && lll1ii3.f3702Ilil) {
                        if ((lll1ii3.f3699I1I + j) - (lll1ii3.f1157IL ? 0 : lll1ii3.f3701ILil) <= 8192) {
                            lll1ii.m2043iILLL1(lll1ii3, (int) j);
                            i1i.f3664I1I -= j;
                            this.f3664I1I += j;
                            return;
                        }
                    }
                    i1i.f3665ILil = lll1ii.Ilil((int) j);
                }
                llL1ii lll1ii4 = i1i.f3665ILil;
                long j2 = lll1ii4.f3699I1I - lll1ii4.f3701ILil;
                i1i.f3665ILil = lll1ii4.ILil();
                llL1ii lll1ii5 = this.f3665ILil;
                if (lll1ii5 == null) {
                    this.f3665ILil = lll1ii4;
                    lll1ii4.f1158iILLL1 = lll1ii4;
                    lll1ii4.f1159lLi1LL = lll1ii4;
                } else {
                    lll1ii5.f1158iILLL1.I1I(lll1ii4);
                    lll1ii4.IL1Iii();
                }
                i1i.f3664I1I -= j2;
                this.f3664I1I += j2;
                j -= j2;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }

    @Override // Ilil.I11li1
    public long read(I1I i1i, long j) {
        if (i1i == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j >= 0) {
            long j2 = this.f3664I1I;
            if (j2 == 0) {
                return -1L;
            }
            if (j > j2) {
                j = j2;
            }
            i1i.write(this, j);
            return j;
        }
        throw new IllegalArgumentException("byteCount < 0: " + j);
    }
}
