package Ilil;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* compiled from: InflaterSource.java */
/* renamed from: Ilil.Ll丨1, reason: invalid class name */
/* loaded from: classes.dex */
public final class Ll1 implements I11li1 {

    /* renamed from: I1I, reason: collision with root package name */
    public final Inflater f3688I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public final lLi1LL f3689ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public boolean f3690Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public int f1156IL;

    public Ll1(lLi1LL lli1ll, Inflater inflater) {
        if (lli1ll == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (inflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.f3689ILil = lli1ll;
        this.f3688I1I = inflater;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final boolean m2030IiL() throws IOException {
        if (!this.f3688I1I.needsInput()) {
            return false;
        }
        m2031();
        if (this.f3688I1I.getRemaining() != 0) {
            throw new IllegalStateException("?");
        }
        if (this.f3689ILil.ILL()) {
            return true;
        }
        llL1ii lll1ii = this.f3689ILil.IL1Iii().f3665ILil;
        int i = lll1ii.f3699I1I;
        int i2 = lll1ii.f3701ILil;
        int i3 = i - i2;
        this.f1156IL = i3;
        this.f3688I1I.setInput(lll1ii.f3700IL1Iii, i2, i3);
        return false;
    }

    @Override // Ilil.I11li1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f3690Ilil) {
            return;
        }
        this.f3688I1I.end();
        this.f3690Ilil = true;
        this.f3689ILil.close();
    }

    @Override // Ilil.I11li1
    public long read(I1I i1i, long j) throws DataFormatException, IOException {
        boolean zM2030IiL;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.f3690Ilil) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return 0L;
        }
        do {
            zM2030IiL = m2030IiL();
            try {
                llL1ii lll1iiI1 = i1i.I1(1);
                int iInflate = this.f3688I1I.inflate(lll1iiI1.f3700IL1Iii, lll1iiI1.f3699I1I, (int) Math.min(j, 8192 - lll1iiI1.f3699I1I));
                if (iInflate > 0) {
                    lll1iiI1.f3699I1I += iInflate;
                    long j2 = iInflate;
                    i1i.f3664I1I += j2;
                    return j2;
                }
                if (!this.f3688I1I.finished() && !this.f3688I1I.needsDictionary()) {
                }
                m2031();
                if (lll1iiI1.f3701ILil != lll1iiI1.f3699I1I) {
                    return -1L;
                }
                i1i.f3665ILil = lll1iiI1.ILil();
                lIlii.IL1Iii(lll1iiI1);
                return -1L;
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        } while (!zM2030IiL);
        throw new EOFException("source exhausted prematurely");
    }

    @Override // Ilil.I11li1, Ilil.iIlLiL
    public lL timeout() {
        return this.f3689ILil.timeout();
    }

    /* renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final void m2031() throws IOException {
        int i = this.f1156IL;
        if (i == 0) {
            return;
        }
        int remaining = i - this.f3688I1I.getRemaining();
        this.f1156IL -= remaining;
        this.f3689ILil.I11L(remaining);
    }
}
