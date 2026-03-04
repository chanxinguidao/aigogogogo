package Ilil;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

/* compiled from: RealBufferedSink.java */
/* loaded from: classes.dex */
public final class Lil implements IL {

    /* renamed from: I1I, reason: collision with root package name */
    public final iIlLiL f3682I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public final I1I f3683ILil = new I1I();

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean f1154IL;

    public Lil(iIlLiL iillil) {
        Objects.requireNonNull(iillil, "sink == null");
        this.f3682I1I = iillil;
    }

    @Override // Ilil.IL
    public long I11li1(I11li1 i11li1) throws IOException {
        if (i11li1 == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long j2 = i11li1.read(this.f3683ILil, 8192L);
            if (j2 == -1) {
                return j;
            }
            j += j2;
            mo1979ILl();
        }
    }

    @Override // Ilil.IL
    public IL I1I() throws IOException {
        if (this.f1154IL) {
            throw new IllegalStateException("closed");
        }
        long jM1980I = this.f3683ILil.m1980I();
        if (jM1980I > 0) {
            this.f3682I1I.write(this.f3683ILil, jM1980I);
        }
        return this;
    }

    @Override // Ilil.IL
    public I1I IL1Iii() {
        return this.f3683ILil;
    }

    @Override // Ilil.IL
    /* renamed from: IL丨丨l */
    public IL mo1979ILl() throws IOException {
        if (this.f1154IL) {
            throw new IllegalStateException("closed");
        }
        long jM1987LlIl = this.f3683ILil.m1987LlIl();
        if (jM1987LlIl > 0) {
            this.f3682I1I.write(this.f3683ILil, jM1987LlIl);
        }
        return this;
    }

    @Override // Ilil.IL
    /* renamed from: I丨L */
    public IL mo1982IL(int i) throws IOException {
        if (this.f1154IL) {
            throw new IllegalStateException("closed");
        }
        this.f3683ILil.m1994iIl1il(i);
        mo1979ILl();
        return this;
    }

    @Override // Ilil.IL
    public IL LL1IL(iILLL1 iilll1) throws IOException {
        if (this.f1154IL) {
            throw new IllegalStateException("closed");
        }
        this.f3683ILil.m2010i11i(iilll1);
        mo1979ILl();
        return this;
    }

    @Override // Ilil.IL
    public IL LlLI1(String str) throws IOException {
        if (this.f1154IL) {
            throw new IllegalStateException("closed");
        }
        this.f3683ILil.Liil1L1l(str);
        mo1979ILl();
        return this;
    }

    @Override // Ilil.IL
    /* renamed from: Ll丨1 */
    public IL mo1989Ll1(int i) throws IOException {
        if (this.f1154IL) {
            throw new IllegalStateException("closed");
        }
        this.f3683ILil.l1Lll(i);
        mo1979ILl();
        return this;
    }

    @Override // Ilil.IL
    /* renamed from: L丨1l */
    public OutputStream mo1990L1l() {
        return new IL1Iii();
    }

    @Override // Ilil.iIlLiL, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f1154IL) {
            return;
        }
        try {
            I1I i1i = this.f3683ILil;
            long j = i1i.f3664I1I;
            if (j > 0) {
                this.f3682I1I.write(i1i, j);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.f3682I1I.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f1154IL = true;
        if (th == null) {
            return;
        }
        I11L.Ilil(th);
        throw null;
    }

    @Override // Ilil.IL, Ilil.iIlLiL, java.io.Flushable
    public void flush() throws IOException {
        if (this.f1154IL) {
            throw new IllegalStateException("closed");
        }
        I1I i1i = this.f3683ILil;
        long j = i1i.f3664I1I;
        if (j > 0) {
            this.f3682I1I.write(i1i, j);
        }
        this.f3682I1I.flush();
    }

    @Override // Ilil.IL
    public IL iIi1(byte[] bArr, int i, int i2) throws IOException {
        if (this.f1154IL) {
            throw new IllegalStateException("closed");
        }
        this.f3683ILil.lL(bArr, i, i2);
        mo1979ILl();
        return this;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f1154IL;
    }

    @Override // Ilil.IL
    /* renamed from: l1IIi1丨 */
    public IL mo2001l1IIi1(long j) throws IOException {
        if (this.f1154IL) {
            throw new IllegalStateException("closed");
        }
        this.f3683ILil.I1IILIIL(j);
        mo1979ILl();
        return this;
    }

    @Override // Ilil.IL
    /* renamed from: lI丨II */
    public IL mo2004lIII(byte[] bArr) throws IOException {
        if (this.f1154IL) {
            throw new IllegalStateException("closed");
        }
        this.f3683ILil.L1iI1(bArr);
        mo1979ILl();
        return this;
    }

    @Override // Ilil.IL
    /* renamed from: l丨Li1LL */
    public IL mo2007lLi1LL(int i) throws IOException {
        if (this.f1154IL) {
            throw new IllegalStateException("closed");
        }
        this.f3683ILil.m2002lIIiIlL(i);
        mo1979ILl();
        return this;
    }

    @Override // Ilil.iIlLiL
    public lL timeout() {
        return this.f3682I1I.timeout();
    }

    public String toString() {
        return "buffer(" + this.f3682I1I + ")";
    }

    @Override // Ilil.iIlLiL
    public void write(I1I i1i, long j) throws IOException {
        if (this.f1154IL) {
            throw new IllegalStateException("closed");
        }
        this.f3683ILil.write(i1i, j);
        mo1979ILl();
    }

    @Override // Ilil.IL
    /* renamed from: 丨lL */
    public IL mo2014lL(long j) throws IOException {
        if (this.f1154IL) {
            throw new IllegalStateException("closed");
        }
        this.f3683ILil.ill1LI1l(j);
        mo1979ILl();
        return this;
    }

    /* compiled from: RealBufferedSink.java */
    public class IL1Iii extends OutputStream {
        public IL1Iii() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws Throwable {
            Lil.this.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            Lil lil = Lil.this;
            if (lil.f1154IL) {
                return;
            }
            lil.flush();
        }

        public String toString() {
            return Lil.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            Lil lil = Lil.this;
            if (lil.f1154IL) {
                throw new IOException("closed");
            }
            lil.f3683ILil.l1Lll((byte) i);
            Lil.this.mo1979ILl();
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            Lil lil = Lil.this;
            if (!lil.f1154IL) {
                lil.f3683ILil.lL(bArr, i, i2);
                Lil.this.mo1979ILl();
                return;
            }
            throw new IOException("closed");
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (!this.f1154IL) {
            int iWrite = this.f3683ILil.write(byteBuffer);
            mo1979ILl();
            return iWrite;
        }
        throw new IllegalStateException("closed");
    }
}
