package Ilil;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* compiled from: GzipSource.java */
/* loaded from: classes.dex */
public final class ILL implements I11li1 {

    /* renamed from: I1I, reason: collision with root package name */
    public final lLi1LL f3675I1I;

    /* renamed from: Ilil, reason: collision with root package name */
    public final Ll1 f3677Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final Inflater f1152IL;

    /* renamed from: ILil, reason: collision with root package name */
    public int f3676ILil = 0;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final CRC32 f1153lLi1LL = new CRC32();

    public ILL(I11li1 i11li1) {
        if (i11li1 == null) {
            throw new IllegalArgumentException("source == null");
        }
        Inflater inflater = new Inflater(true);
        this.f1152IL = inflater;
        lLi1LL lli1llM2034IL = lIiI.m2034IL(i11li1);
        this.f3675I1I = lli1llM2034IL;
        this.f3677Ilil = new Ll1(lli1llM2034IL, inflater);
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final void m2022IiL(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    /* renamed from: L11丨, reason: contains not printable characters */
    public final void m2023L11() throws IOException {
        m2022IiL("CRC", this.f3675I1I.mo2015l(), (int) this.f1153lLi1LL.getValue());
        m2022IiL("ISIZE", this.f3675I1I.mo2015l(), (int) this.f1152IL.getBytesWritten());
    }

    /* renamed from: LlIl丨, reason: contains not printable characters */
    public final void m2024LlIl(I1I i1i, long j, long j2) {
        llL1ii lll1ii = i1i.f3665ILil;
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
            int iMin = (int) Math.min(lll1ii.f3699I1I - r7, j2);
            this.f1153lLi1LL.update(lll1ii.f3700IL1Iii, (int) (lll1ii.f3701ILil + j), iMin);
            j2 -= iMin;
            lll1ii = lll1ii.f1159lLi1LL;
            j = 0;
        }
    }

    @Override // Ilil.I11li1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f3677Ilil.close();
    }

    @Override // Ilil.I11li1
    public long read(I1I i1i, long j) throws DataFormatException, IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (j == 0) {
            return 0L;
        }
        if (this.f3676ILil == 0) {
            m2025();
            this.f3676ILil = 1;
        }
        if (this.f3676ILil == 1) {
            long j2 = i1i.f3664I1I;
            long j3 = this.f3677Ilil.read(i1i, j);
            if (j3 != -1) {
                m2024LlIl(i1i, j2, j3);
                return j3;
            }
            this.f3676ILil = 2;
        }
        if (this.f3676ILil == 2) {
            m2023L11();
            this.f3676ILil = 3;
            if (!this.f3675I1I.ILL()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // Ilil.I11li1, Ilil.iIlLiL
    public lL timeout() {
        return this.f3675I1I.timeout();
    }

    /* renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final void m2025() throws IOException {
        this.f3675I1I.llI(10L);
        byte bLLL = this.f3675I1I.IL1Iii().LLL(3L);
        boolean z = ((bLLL >> 1) & 1) == 1;
        if (z) {
            m2024LlIl(this.f3675I1I.IL1Iii(), 0L, 10L);
        }
        m2022IiL("ID1ID2", 8075, this.f3675I1I.mo2016());
        this.f3675I1I.I11L(8L);
        if (((bLLL >> 2) & 1) == 1) {
            this.f3675I1I.llI(2L);
            if (z) {
                m2024LlIl(this.f3675I1I.IL1Iii(), 0L, 2L);
            }
            long jMo1984L111 = this.f3675I1I.IL1Iii().mo1984L111();
            this.f3675I1I.llI(jMo1984L111);
            if (z) {
                m2024LlIl(this.f3675I1I.IL1Iii(), 0L, jMo1984L111);
            }
            this.f3675I1I.I11L(jMo1984L111);
        }
        if (((bLLL >> 3) & 1) == 1) {
            long jMo2012iILLl = this.f3675I1I.mo2012iILLl((byte) 0);
            if (jMo2012iILLl == -1) {
                throw new EOFException();
            }
            if (z) {
                m2024LlIl(this.f3675I1I.IL1Iii(), 0L, jMo2012iILLl + 1);
            }
            this.f3675I1I.I11L(jMo2012iILLl + 1);
        }
        if (((bLLL >> 4) & 1) == 1) {
            long jMo2012iILLl2 = this.f3675I1I.mo2012iILLl((byte) 0);
            if (jMo2012iILLl2 == -1) {
                throw new EOFException();
            }
            if (z) {
                m2024LlIl(this.f3675I1I.IL1Iii(), 0L, jMo2012iILLl2 + 1);
            }
            this.f3675I1I.I11L(jMo2012iILLl2 + 1);
        }
        if (z) {
            m2022IiL("FHCRC", this.f3675I1I.mo1984L111(), (short) this.f1153lLi1LL.getValue());
            this.f1153lLi1LL.reset();
        }
    }
}
